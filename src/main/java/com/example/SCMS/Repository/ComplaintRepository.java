package com.example.SCMS.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.SCMS.Model.CategoryType;
import com.example.SCMS.Model.Complaint;
import com.example.SCMS.Model.StatusType;

public interface ComplaintRepository extends JpaRepository<Complaint,Long>{
   List<Complaint> findByAssignedStaffId(Long staffId);
    
    List<Complaint> findByUserId(Long userId);
    
    List<Complaint> findByStatus(StatusType status);
    
    List<Complaint> findByCategory(CategoryType category);
    
    List<Complaint> findByAssignedStaffIdAndStatus(Long staffId, StatusType status);
    
    @Query("SELECT c FROM Complaint c WHERE c.assignedStaff.id = :staffId AND c.status = :status ORDER BY c.createdAt DESC")
    List<Complaint> findStaffComplaintsByStatus(@Param("staffId") Long staffId, @Param("status") StatusType status);
    
    @Query("SELECT c FROM Complaint c WHERE c.user.id = :userId ORDER BY c.createdAt DESC")
    List<Complaint> findUserComplaintsOrderByCreatedAtDesc(@Param("userId") Long userId);
    
    @Query("SELECT c FROM Complaint c WHERE c.createdAt BETWEEN :startDate AND :endDate ORDER BY c.createdAt DESC")
    List<Complaint> findComplaintsBetweenDates(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(c) FROM Complaint c WHERE c.status = 'PENDING'")
    long countPendingComplaints();
    
    @Query("SELECT COUNT(c) FROM Complaint c WHERE c.assignedStaff.id = :staffId AND c.status = :status")
    long countComplaintsByStaffAndStatus(@Param("staffId") Long staffId, @Param("status") StatusType status);
}