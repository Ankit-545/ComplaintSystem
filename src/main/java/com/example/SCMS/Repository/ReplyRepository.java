package com.example.SCMS.Repository;

import com.example.SCMS.Model.Reply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReplyRepository extends JpaRepository<Reply, Long> {
    
    List<Reply> findByComplaintId(Long complaintId);
    
    List<Reply> findByComplaintIdOrderByCreatedAtDesc(Long complaintId);
    
    List<Reply> findByStaffMemberId(Long staffId);
    
    @Query("SELECT r FROM Reply r WHERE r.complaint.id = :complaintId AND r.isInternalNote = false ORDER BY r.createdAt DESC")
    List<Reply> findVisibleRepliesByComplaintId(@Param("complaintId") Long complaintId);
    
    @Query("SELECT COUNT(r) FROM Reply r WHERE r.complaint.id = :complaintId")
    long countRepliesByComplaintId(@Param("complaintId") Long complaintId);
}