package com.example.SCMS.Service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.SCMS.Model.Complaint;
import com.example.SCMS.Model.Feedback;
import com.example.SCMS.Model.StatusType;
import com.example.SCMS.Repository.ComplaintRepository;
import com.example.SCMS.Repository.FeedbackRepository;

import java.util.Optional;

@Service
public class FeedbackService {
    
    @Autowired
    private FeedbackRepository feedbackRepository;
    
    @Autowired
    private ComplaintRepository complaintRepository;
    
    @Transactional
    public Feedback addFeedback(Long complaintId, int rating, String comments) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        
        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new EntityNotFoundException("Complaint not found with id: " + complaintId));
        
        if (!complaint.getStatus().equals(StatusType.RESOLVED)) {
            throw new IllegalArgumentException("Feedback can only be given for resolved complaints");
        }
        
        Optional<Feedback> existingFeedback = feedbackRepository.findByComplaintId(complaintId);
        if (existingFeedback.isPresent()) {
            throw new IllegalArgumentException("Feedback already exists for this complaint");
        }
        
        Feedback feedback = new Feedback();
        feedback.setComplaint(complaint);
        feedback.setRating(rating);
        feedback.setComments(comments);
        
        return feedbackRepository.save(feedback);
    }
    
    @Transactional(readOnly = true)
    public Feedback getFeedbackByComplaintId(Long complaintId) {
        return feedbackRepository.findByComplaintId(complaintId)
                .orElseThrow(() -> new EntityNotFoundException("Feedback not found for complaint id: " + complaintId));
    }
    
    @Transactional(readOnly = true)
    public Optional<Feedback> getFeedbackByComplaintIdOptional(Long complaintId) {
        return feedbackRepository.findByComplaintId(complaintId);
    }
    
    @Transactional
    public Feedback updateFeedback(Long feedbackId, int rating, String comments) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        
        Feedback feedback = feedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new EntityNotFoundException("Feedback not found with id: " + feedbackId));
        
        feedback.setRating(rating);
        feedback.setComments(comments);
        
        return feedbackRepository.save(feedback);
    }
    
    @Transactional
    public void deleteFeedback(Long feedbackId) {
        Feedback feedback = feedbackRepository.findById(feedbackId)
                .orElseThrow(() -> new EntityNotFoundException("Feedback not found with id: " + feedbackId));
        
        feedbackRepository.delete(feedback);
    }
    
    @Transactional(readOnly = true)
    public Double getAverageRatingForStaff(Long staffId) {
        return feedbackRepository.getAverageRatingForStaff(staffId);
    }
    
    @Transactional(readOnly = true)
    public long getFeedbackCountForStaff(Long staffId) {
        return feedbackRepository.countFeedbackForStaff(staffId);
    }
}