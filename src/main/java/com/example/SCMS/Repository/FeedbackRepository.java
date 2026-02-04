package com.example.SCMS.Repository;


import com.example.SCMS.Model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    
    Optional<Feedback> findByComplaintId(Long complaintId);
    
    @Query("SELECT AVG(f.rating) FROM Feedback f WHERE f.complaint.assignedStaff.id = :staffId")
    Double getAverageRatingForStaff(@Param("staffId") Long staffId);
    
    @Query("SELECT COUNT(f) FROM Feedback f WHERE f.complaint.assignedStaff.id = :staffId")
    long countFeedbackForStaff(@Param("staffId") Long staffId);
}