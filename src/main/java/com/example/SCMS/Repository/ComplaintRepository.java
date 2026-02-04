package com.example.SCMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SCMS.Model.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint,Long>{
      List<Complaint> findByAssignedStaffId(Long assignedStaffId);
    
}
