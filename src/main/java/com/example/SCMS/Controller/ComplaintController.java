package com.example.SCMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SCMS.Model.Complaint;
import com.example.SCMS.Model.StatusType;
import com.example.SCMS.Service.ComplaintService;

@RestController
@RequestMapping("/complaint")
@CrossOrigin(origins = "*")
public class ComplaintController {
    
    @Autowired
    private ComplaintService complaintService;

  @PostMapping("/submit")
public ResponseEntity<?> submitComplaint(@RequestBody Complaint complaint) {

    if (complaint.getCategory() == null) {
        return ResponseEntity
                .badRequest()
                .body("Category is required");
    }

    Complaint savedComplaint = complaintService.submit(complaint);

    if (savedComplaint == null) {
        return ResponseEntity
                .badRequest()
                .body("Invalid category or no staff assigned");
    }

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(savedComplaint);
}

    
    @GetMapping("/getAll")
    public ResponseEntity<?> getAllComplaints(){
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @GetMapping("/getComplaint/{id}")
    public ResponseEntity<List<Complaint>> getComplaintById(@PathVariable Long id){
        System.out.println("ID in Controller: " + id);
        System.out.println("Complaint in Controller: " + complaintService.getComplaintById(id));
        return ResponseEntity.ok(complaintService.getComplaintById(id));
    }

    @GetMapping("/staff/{staffId}")
    public ResponseEntity<List<Complaint>> getComplaintsByStaffId(
        @PathVariable Long staffId) {

    List<Complaint> complaints =
            complaintService.getComplaintsByAssignedStaffId(staffId);

    if (complaints.isEmpty()) {
        return ResponseEntity.noContent().build(); // 204
    }

    return ResponseEntity.ok(complaints);
}


    @PutMapping("/update/{id}/{status}")
    public ResponseEntity<?> updateComplaint(@RequestBody Complaint complaint, @PathVariable Long id, @PathVariable String status){
        complaint.setId(id);
        complaint.setStatus(StatusType.valueOf(status.toUpperCase()));
        return ResponseEntity.ok(complaintService.update(complaint));
    }
}
