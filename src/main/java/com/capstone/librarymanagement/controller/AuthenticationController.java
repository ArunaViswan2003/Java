package com.capstone.librarymanagement.controller;
import com.capstone.librarymanagement.DTO.LoginRequestDto;
import com.capstone.librarymanagement.Exception.InvalidCredentialsException;
import com.capstone.librarymanagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> userLogin(@RequestBody @Valid LoginRequestDto loginRequest) throws InvalidCredentialsException {
        return ResponseEntity.status(HttpStatus.OK).body(userService.userLogin(loginRequest));
    }
}



