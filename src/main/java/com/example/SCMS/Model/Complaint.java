package com.example.SCMS.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private CategoryType category ;

    private String description ;

    @Enumerated(EnumType.STRING)
    private StatusType status ;

    @Column(nullable = false)
    private LocalDateTime date = LocalDateTime.now();

    private Long userId ;

    private Long assignedStaffId ;


    @PrePersist
public void setDateOnCreate() {
    if (date == null) {
        date = LocalDateTime.now();
    }
}
}
