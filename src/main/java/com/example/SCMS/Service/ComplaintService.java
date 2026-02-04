package com.example.SCMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.SCMS.Model.CategoryType;
import com.example.SCMS.Model.Complaint;
import com.example.SCMS.Model.RoleType;
import com.example.SCMS.Model.StatusType;
import com.example.SCMS.Model.User;
import com.example.SCMS.Repository.ComplaintRepository;
import com.example.SCMS.Repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class ComplaintService {
    
    @Autowired
    private ComplaintRepository complaintRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    private static final Long DAMAGE_STAFF_ID = 3L;
    private static final Long DELAY_STAFF_ID = 5L;
    private static final Long WRONG_PRODUCT_STAFF_ID = 4L;
    
    @Transactional
    public Complaint submitComplaint(Complaint complaint) {
        if (complaint.getCategory() == null) {
            throw new IllegalArgumentException("Category is required");
        }
        
        if (complaint.getUser() == null || complaint.getUser().getId() == null) {
            throw new IllegalArgumentException("User is required");
        }
        
        complaint.setStatus(StatusType.PENDING);
        
        User assignedStaff = assignStaffByCategory(complaint.getCategory());
        complaint.setAssignedStaff(assignedStaff);
        
        return complaintRepository.save(complaint);
    }
    
    private User assignStaffByCategory(CategoryType category) {
        Long staffId;
        
        switch (category) {
            case DAMAGE:
                staffId = DAMAGE_STAFF_ID;
                break;
            case DELAY:
                staffId = DELAY_STAFF_ID;
                break;
            case WRONG_PRODUCT:
                staffId = WRONG_PRODUCT_STAFF_ID;
                break;
            default:
                throw new IllegalArgumentException("Invalid category: " + category);
        }
        
        return userRepository.findById(staffId)
                .orElseThrow(() -> new EntityNotFoundException("Staff member not found for category: " + category));
    }
    
    @Transactional
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }
    
    @Transactional
    public Complaint getComplaintById(Long id) {
        return complaintRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Complaint not found with id: " + id));
    }
    
    @Transactional
    public List<Complaint> getComplaintsByUserId(Long userId) {
         userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));
        return complaintRepository.findUserComplaintsOrderByCreatedAtDesc(userId);
    }
    
    @Transactional
    public List<Complaint> getComplaintsByAssignedStaffId(Long staffId) {
        User staff = userRepository.findById(staffId)
                .orElseThrow(() -> new EntityNotFoundException("Staff member not found with id: " + staffId));
        
        if (!staff.getRole().equals(RoleType.STAFF)) {
            throw new IllegalArgumentException("User is not a staff member");
        }
        
        return complaintRepository.findByAssignedStaffId(staffId);
    }
    
    @Transactional
    public List<Complaint> getComplaintsByStatus(StatusType status) {
        return complaintRepository.findByStatus(status);
    }
    
    @Transactional
    public Complaint updateComplaintStatus(Long complaintId, StatusType newStatus) {
        Complaint complaint = getComplaintById(complaintId);
        complaint.setStatus(newStatus);
        return complaintRepository.save(complaint);
    }
    
    @Transactional
    public Complaint updateComplaint(Long id, Complaint complaintDetails) {
        Complaint existingComplaint = getComplaintById(id);
        
        if (complaintDetails.getDescription() != null && !complaintDetails.getDescription().isEmpty()) {
            existingComplaint.setDescription(complaintDetails.getDescription());
        }
        
        if (complaintDetails.getCategory() != null) {
            existingComplaint.setCategory(complaintDetails.getCategory());
        }
        
        if (complaintDetails.getStatus() != null) {
            existingComplaint.setStatus(complaintDetails.getStatus());
        }
        
        return complaintRepository.save(existingComplaint);
    }
    
    @Transactional
    public void deleteComplaint(Long id) {
        Complaint complaint = getComplaintById(id);
        complaintRepository.delete(complaint);
    }
    
    @Transactional
    public long getPendingComplaintsCount() {
        return complaintRepository.countPendingComplaints();
    }
    
    @Transactional
    public List<Complaint> getStaffComplaintsByStatus(Long staffId, StatusType status) {
        return complaintRepository.findStaffComplaintsByStatus(staffId, status);
    }
}