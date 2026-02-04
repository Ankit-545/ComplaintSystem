package com.example.SCMS.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.SCMS.Model.Feedback;
import com.example.SCMS.Service.FeedbackService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/feedback")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class FeedbackController {
    
    @Autowired
    private FeedbackService feedbackService;
    
    @PostMapping("/complaint/{complaintId}")
    public ResponseEntity<?> addFeedback(@PathVariable Long complaintId,
                                         @Valid @RequestBody Map<String, Object> request) {
        try {
            Integer rating = (Integer) request.get("rating");
            String comments = (String) request.getOrDefault("comments", "");
            
            if (rating == null) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Rating is required");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Feedback feedback = feedbackService.addFeedback(complaintId, rating, comments);
            return ResponseEntity.status(HttpStatus.CREATED).body(feedback);
        } catch (IllegalArgumentException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while adding feedback");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/complaint/{complaintId}")
    public ResponseEntity<?> getFeedbackByComplaintId(@PathVariable Long complaintId) {
        try {
            var feedback = feedbackService.getFeedbackByComplaintIdOptional(complaintId);
            if (feedback.isPresent()) {
                return ResponseEntity.ok(feedback.get());
            } else {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "No feedback found for this complaint");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching feedback");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @PutMapping("/{feedbackId}")
    public ResponseEntity<?> updateFeedback(@PathVariable Long feedbackId,
                                           @Valid @RequestBody Map<String, Object> request) {
        try {
            Integer rating = (Integer) request.get("rating");
            String comments = (String) request.getOrDefault("comments", "");
            
            if (rating == null) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Rating is required");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Feedback updatedFeedback = feedbackService.updateFeedback(feedbackId, rating, comments);
            return ResponseEntity.ok(updatedFeedback);
        } catch (IllegalArgumentException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while updating feedback");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<?> deleteFeedback(@PathVariable Long feedbackId) {
        try {
            feedbackService.deleteFeedback(feedbackId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Feedback deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while deleting feedback");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/staff/{staffId}/average-rating")
    public ResponseEntity<?> getAverageRatingForStaff(@PathVariable Long staffId) {
        try {
            Double averageRating = feedbackService.getAverageRatingForStaff(staffId);
            long feedbackCount = feedbackService.getFeedbackCountForStaff(staffId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("staff_id", staffId);
            response.put("average_rating", averageRating != null ? averageRating : 0.0);
            response.put("feedback_count", feedbackCount);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching staff rating");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}