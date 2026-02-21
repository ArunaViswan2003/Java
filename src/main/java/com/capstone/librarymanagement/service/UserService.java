package com.capstone.librarymanagement.service;
import com.capstone.librarymanagement.DTO.LoginRequestDto;

import com.capstone.librarymanagement.DTO.UserResponseDto;
import com.capstone.librarymanagement.DTO.UserRequestDto;
import com.capstone.librarymanagement.enumerator.Role;
import com.capstone.librarymanagement.enumerator.Status;
import com.capstone.librarymanagement.model.User;

import java.util.List;
import java.util.Map;


public interface UserService {
    public User createUser(UserRequestDto user);
    public User updateUser(Long id, UserResponseDto updateData);
    public void deleteUser(Long id);
    User findById(Long id);
    User findByEmail(String email);
    public User updateUserByEmail(String email, UserResponseDto updateData);
    public Map<String, String> userLogin(LoginRequestDto loginRequest);
    public List<User> getUsers(Role role, Status status);

}
