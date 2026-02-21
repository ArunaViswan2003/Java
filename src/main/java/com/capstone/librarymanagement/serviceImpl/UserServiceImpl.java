package com.capstone.librarymanagement.serviceImpl;
import com.capstone.librarymanagement.DTO.LoginRequestDto;
import com.capstone.librarymanagement.DTO.UserResponseDto;
import com.capstone.librarymanagement.DTO.UserRequestDto;
import com.capstone.librarymanagement.Exception.InvalidCredentialsException;
import com.capstone.librarymanagement.Exception.UserNotFoundException;
import com.capstone.librarymanagement.enumerator.Role;
import com.capstone.librarymanagement.enumerator.Status;
import com.capstone.librarymanagement.jwt.JwtService;
import com.capstone.librarymanagement.model.User;
import com.capstone.librarymanagement.repository.UserRepository;
import com.capstone.librarymanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;
    @Override
    public User createUser(UserRequestDto user){
        Optional<User> existingUser=userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()){
            throw new RuntimeException("Email already exist");
        }
        User newUser= new User();
        newUser.setEmail(user.getEmail());
        newUser.setFullName(user.getFullName());
        if (user.getRole() == null) {
            newUser.setRole(Role.MEMBER);
        } else {
            newUser.setRole(user.getRole());
        }
        if (newUser.getStatus() == null ) {
            newUser.setStatus(Status.ACTIVE);
        }
        newUser.setPhone(user.getPhone());
        newUser.setAddress(user.getAddress());
        newUser.setExternalId(user.getExternalId());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(newUser);
    }
    @Override
    public List<User> getUsers(Role role,Status status){
        List<User> users=userRepository.findAll();
        if (role!=null){
            users = users.stream().filter(u -> u.getRole() == role).toList();
        }
        if (status!=null){
            users = users.stream().filter(u -> u.getStatus() == status).toList();
        }
        return users;
    }



    @Override
    public User updateUser(Long id, UserResponseDto updateData){
        User user=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        if (updateData.getFullName()!=null) user.setFullName(updateData.getFullName());
        if (updateData.getAddress()!=null) user.setAddress(updateData.getAddress());
        if (updateData.getPhone()!=null) user.setPhone(updateData.getPhone());
        if (updateData.getExternalId()!=null) user.setExternalId(updateData.getExternalId());
        if (updateData.getStatus()!=null) user.setStatus(updateData.getStatus());
        if (updateData.getRole()!=null) user.setRole(updateData.getRole());
        return userRepository.save(user);
    }


    public User updateUserByEmail(String email, UserResponseDto updateData) {
        email = email.replace("\"", "").trim();

        User user =userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updateData.getFullName() != null) user.setFullName(updateData.getFullName());
        if (updateData.getAddress() != null) user.setAddress(updateData.getAddress());
        if (updateData.getPhone() != null) user.setPhone(updateData.getPhone());
        if (updateData.getExternalId() != null) user.setExternalId(updateData.getExternalId());
        if (updateData.getStatus() != null) user.setStatus(updateData.getStatus());
        if (updateData.getRole() != null) user.setRole(updateData.getRole());

        return userRepository.save(user);

    }

    @Override
    public void deleteUser(Long id){
        User user=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
            user.setStatus(Status.SUSPENDED);
        userRepository.save(user);
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }



    @Override
    public Map<String, String> userLogin(LoginRequestDto loginRequest) throws InvalidCredentialsException {
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found with provided email"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String roleAsString = user.getRole().name();
        String token = jwtService.generateToken(user.getEmail(), roleAsString);

        Map<String, String> loginResponse = new HashMap<>();
        loginResponse.put("email", user.getEmail());
        loginResponse.put("role", roleAsString);
        loginResponse.put("token", token);

        return loginResponse;
    }


}

