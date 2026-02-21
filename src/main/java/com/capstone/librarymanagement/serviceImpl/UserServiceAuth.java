package com.capstone.librarymanagement.serviceImpl;
import com.capstone.librarymanagement.DTO.LoginRequestDto;
import java.util.HashMap;
import java.util.Map;

public class UserServiceAuth {

    private static final String ADMIN_EMAIL = "aruna@gmail.com";
    private static final String ADMIN_PASSWORD = "aruna@1234";

    public Map<String, Object> authenticate(LoginRequestDto request) {
        Map<String, Object> response = new HashMap<>();
        if (ADMIN_EMAIL.equals(request.getEmail()) && ADMIN_PASSWORD.equals(request.getPassword())) {
            response.put("success", true);
            response.put("message", "Login successful");
        } else {
            response.put("success", false);
            response.put("message", "Invalid credentials");
        }
        return response;
    }
}
