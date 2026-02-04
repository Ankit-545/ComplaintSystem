package com.example.SCMS.Service;



import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.SCMS.Model.Complaint;
import com.example.SCMS.Model.Reply;
import com.example.SCMS.Model.RoleType;
import com.example.SCMS.Model.User;
import com.example.SCMS.Repository.ComplaintRepository;
import com.example.SCMS.Repository.ReplyRepository;
import com.example.SCMS.Repository.UserRepository;

import java.util.List;

@Service
public class ReplyService {
    
    @Autowired
    private ReplyRepository replyRepository;
    
    @Autowired
    private ComplaintRepository complaintRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public Reply addReply(Long complaintId, Long staffId, String message, Boolean isInternalNote) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new EntityNotFoundException("Complaint not found with id: " + complaintId));
        
        User staffMember = userRepository.findById(staffId)
                .orElseThrow(() -> new EntityNotFoundException("Staff member not found with id: " + staffId));
        
        if (!staffMember.getRole().equals(RoleType.STAFF)) {
            throw new IllegalArgumentException("Only staff members can add replies");
        }
        
        Reply reply = new Reply();
        reply.setMessage(message);
        reply.setComplaint(complaint);
        reply.setStaffMember(staffMember);
        reply.setIsInternalNote(isInternalNote != null ? isInternalNote : false);
        
        return replyRepository.save(reply);
    }
    
    @Transactional(readOnly = true)
    public List<Reply> getRepliesByComplaintId(Long complaintId) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new EntityNotFoundException("Complaint not found with id: " + complaintId));
        
        return replyRepository.findByComplaintIdOrderByCreatedAtDesc(complaintId);
    }
    
    @Transactional(readOnly = true)
    public List<Reply> getVisibleRepliesByComplaintId(Long complaintId) {
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new EntityNotFoundException("Complaint not found with id: " + complaintId));
        
        return replyRepository.findVisibleRepliesByComplaintId(complaintId);
    }
    
    @Transactional(readOnly = true)
    public List<Reply> getRepliesByStaffId(Long staffId) {
        User staff = userRepository.findById(staffId)
                .orElseThrow(() -> new EntityNotFoundException("Staff member not found with id: " + staffId));
        
        if (!staff.getRole().equals(RoleType.STAFF)) {
            throw new IllegalArgumentException("User is not a staff member");
        }
        
        return replyRepository.findByStaffMemberId(staffId);
    }
    
    @Transactional
    public Reply updateReply(Long replyId, String updatedMessage) {
        Reply reply = replyRepository.findById(replyId)
                .orElseThrow(() -> new EntityNotFoundException("Reply not found with id: " + replyId));
        
        reply.setMessage(updatedMessage);
        return replyRepository.save(reply);
    }
    
    @Transactional
    public void deleteReply(Long replyId) {
        Reply reply = replyRepository.findById(replyId)
                .orElseThrow(() -> new EntityNotFoundException("Reply not found with id: " + replyId));
        
        replyRepository.delete(reply);
    }
    
    @Transactional(readOnly = true)
    public Reply getReplyById(Long replyId) {
        return replyRepository.findById(replyId)
                .orElseThrow(() -> new EntityNotFoundException("Reply not found with id: " + replyId));
    }
    
    @Transactional(readOnly = true)
    public long getReplyCountByComplaintId(Long complaintId) {
        return replyRepository.countRepliesByComplaintId(complaintId);
    }
}