package com.example.SCMS.Controller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.SCMS.Model.Reply;
import com.example.SCMS.Service.ReplyService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reply")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ReplyController {
    
    @Autowired
    private ReplyService replyService;
    
    @PostMapping
    public ResponseEntity<?> addReply(@RequestParam Long complaintId, 
                                      @RequestParam Long staffId, 
                                      @RequestParam String message,
                                      @RequestParam(required = false) Boolean isInternalNote) {
        try {
            if (message == null || message.trim().isEmpty()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Message cannot be empty");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Reply reply = replyService.addReply(complaintId, staffId, message, isInternalNote);
            return ResponseEntity.status(HttpStatus.CREATED).body(reply);
        } catch (IllegalArgumentException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while adding reply");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @PostMapping("/complaint/{complaintId}/staff/{staffId}")
    public ResponseEntity<?> addReplyWithBody(@PathVariable Long complaintId,
                                              @PathVariable Long staffId,
                                              @Valid @RequestBody Map<String, Object> request) {
        try {
            String message = (String) request.get("message");
            Boolean isInternalNote = (Boolean) request.getOrDefault("isInternalNote", false);
            
            if (message == null || message.trim().isEmpty()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Message cannot be empty");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Reply reply = replyService.addReply(complaintId, staffId, message, isInternalNote);
            return ResponseEntity.status(HttpStatus.CREATED).body(reply);
        } catch (IllegalArgumentException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while adding reply");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/complaint/{complaintId}")
    public ResponseEntity<?> getRepliesByComplaintId(@PathVariable Long complaintId) {
        try {
            List<Reply> replies = replyService.getRepliesByComplaintId(complaintId);
            return ResponseEntity.ok(replies);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching replies");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/complaint/{complaintId}/visible")
    public ResponseEntity<?> getVisibleRepliesByComplaintId(@PathVariable Long complaintId) {
        try {
            List<Reply> replies = replyService.getVisibleRepliesByComplaintId(complaintId);
            return ResponseEntity.ok(replies);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching replies");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/staff/{staffId}")
    public ResponseEntity<?> getRepliesByStaffId(@PathVariable Long staffId) {
        try {
            List<Reply> replies = replyService.getRepliesByStaffId(staffId);
            return ResponseEntity.ok(replies);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching staff replies");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/{replyId}")
    public ResponseEntity<?> getReplyById(@PathVariable Long replyId) {
        try {
            Reply reply = replyService.getReplyById(replyId);
            return ResponseEntity.ok(reply);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Reply not found with id: " + replyId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }
    
    @PutMapping("/{replyId}")
    public ResponseEntity<?> updateReply(@PathVariable Long replyId, @RequestParam String message) {
        try {
            if (message == null || message.trim().isEmpty()) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Message cannot be empty");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            
            Reply updatedReply = replyService.updateReply(replyId, message);
            return ResponseEntity.ok(updatedReply);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while updating reply");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @DeleteMapping("/{replyId}")
    public ResponseEntity<?> deleteReply(@PathVariable Long replyId) {
        try {
            replyService.deleteReply(replyId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Reply deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while deleting reply");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/complaint/{complaintId}/count")
    public ResponseEntity<?> getReplyCountByComplaintId(@PathVariable Long complaintId) {
        try {
            long count = replyService.getReplyCountByComplaintId(complaintId);
            Map<String, Long> response = new HashMap<>();
            response.put("reply_count", count);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "An error occurred while fetching reply count");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}