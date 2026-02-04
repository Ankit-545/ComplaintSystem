package com.example.SCMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.SCMS.Model.CategoryType;
import com.example.SCMS.Model.Complaint;
import com.example.SCMS.Model.StatusType;
import com.example.SCMS.Repository.ComplaintRepository;

@Service
public class ComplaintService {
    @Autowired
    private ComplaintRepository complaintRepository;
    
    public Complaint submit(Complaint complaint){
      complaint.setStatus(StatusType.PENDING);
        CategoryType category =  complaint.getCategory();
      if(category.equals(CategoryType.Damage)){
            complaint.setAssignedStaffId(Long.valueOf(3));
      }
      else if(category.equals(CategoryType.Delay)){
        complaint.setAssignedStaffId(Long.valueOf(5));
    }
    else if(category.equals(CategoryType.WrongProduct)){
         complaint.setAssignedStaffId(Long.valueOf(4));
    }
    else {
    return null; 
}

        return complaintRepository.save(complaint);
}

    public List<Complaint> getAllComplaints(){
    return complaintRepository.findAll();
    }

    public Complaint update(Complaint complaint) {
        Complaint existingComplaint = complaintRepository.findById(complaint.getId()).orElse(null);
        if(existingComplaint != null){
            existingComplaint.setStatus(complaint.getStatus());
            return complaintRepository.save(existingComplaint);
        }
        return null;
        
    }

    public @jakarta.annotation.Nullable List<Complaint> getComplaintById(Long id) {

        return complaintRepository.findById(id).map(List::of).orElse(null);
        
    }

    public List<Complaint> getComplaintsByAssignedStaffId(Long staffId) {
    return complaintRepository.findByAssignedStaffId(staffId);
}
}

