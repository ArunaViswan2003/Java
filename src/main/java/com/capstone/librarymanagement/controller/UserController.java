package com.capstone.librarymanagement.controller;
import com.capstone.librarymanagement.DTO.UserResponseDto;
import com.capstone.librarymanagement.DTO.UserRequestDto;
import com.capstone.librarymanagement.enumerator.Role;
import com.capstone.librarymanagement.enumerator.Status;
import com.capstone.librarymanagement.model.User;
import com.capstone.librarymanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.*;
import java.util.List;
import java.util.Map;

@Data
@RestController
@RequestMapping("/user")
public class UserController {
@Autowired
private UserService userService;
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserRequestDto user) {
        try {
            return ResponseEntity.status(201).body(userService.createUser(user));
        } catch (RuntimeException e) {
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> listUser(
            @RequestParam(required = false) Role role,
            @RequestParam(required = false) Status status) {
        return ResponseEntity.ok(userService.getUsers(role, status));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        return ResponseEntity.ok(user);
    }


    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        email = email.replace("\"", "").trim();
        User user = userService.findByEmail(email);
        return ResponseEntity.ok(user);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserResponseDto user) {
        try {
            User updatedUser = userService.updateUser(id, user);
            return ResponseEntity.ok(Map.of(
                    "message", "User updated successfully",
                    "user", updatedUser
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of(
                    "message", e.getMessage()
            ));
        }
    }

    @PatchMapping("/email/{email}")
    public ResponseEntity<?> updateUserByEmail(@PathVariable String email, @RequestBody UserResponseDto updateData) {
        email = email.replace("\"", "").trim();
        try {
            User updatedUser = userService.updateUserByEmail(email, updateData);
            return ResponseEntity.ok(Map.of(
                    "message", "User updated successfully",
                    "user", updatedUser
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of(
                    "message", e.getMessage()
            ));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }


}




