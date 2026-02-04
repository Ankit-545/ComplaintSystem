package com.example.SCMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.SCMS.Model.User;

@Repository
public interface UserRepository extends JpaRepository<User , Long> {
    public User findByEmail( String email );
}
