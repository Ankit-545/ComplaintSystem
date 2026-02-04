package com.example.SCMS.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SCMS.Model.RoleType;
import com.example.SCMS.Model.User;
import com.example.SCMS.Repository.UserRepository;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<?> RegisterUser(@RequestBody User user){
    
        User existingUser = userRepository.findByEmail(user.getEmail());
        System.out.println("Existing User : " + existingUser);
        if (existingUser == null){
            user.setRole(RoleType.USER);
            userRepository.save(user);
           return ResponseEntity.ok(user);
        }
           return ResponseEntity.ok("Already Register");
    }

    @PostMapping("/login")
      public ResponseEntity<?> Login(@RequestBody User user){
        User existingUser = userRepository.findByEmail(user.getEmail());
        System.out.println("Existing User : " + existingUser);
        if(existingUser != null){
            if(existingUser.getPassword().equals(user.getPassword())){
                return ResponseEntity.ok(existingUser);
            }
            return ResponseEntity.ok("Password Invalid");
        }
        return ResponseEntity.ok("User Not Found ");
      }


       @PostMapping("/register/Staff")
    public ResponseEntity<?> RegisterStaff (@RequestBody User user){
    
        User existingUser = userRepository.findByEmail(user.getEmail());
        System.out.println("Existing User : " + existingUser);
        if (existingUser == null){
            user.setRole(RoleType.STAFF);
            userRepository.save(user);
           return ResponseEntity.ok(user);
        }
           return ResponseEntity.ok("Already Register");
    }
    
}
