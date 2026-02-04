package com.example.SCMS.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.SCMS.Model.RoleType;
import com.example.SCMS.Model.User;

@Repository
public interface UserRepository extends JpaRepository<User , Long> {
   Optional<User> findByEmail(String email);
    
    Optional<User> findByUsername(String username);
    
    Optional<User> findByPhoneNumber(String phoneNumber);
    
    List<User> findByRole(RoleType role);
    
    List<User> findByRoleAndIsActive(RoleType role, Boolean isActive);
    
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.isActive = true")
    List<User> findActiveStaff(@Param("role") RoleType role);
    
    boolean existsByEmail(String email);
    
    boolean existsByUsername(String username);
}
