package com.WorkWave.JobPortal.Service;

import com.WorkWave.JobPortal.DTO.LoginRequest;
import com.WorkWave.JobPortal.DTO.LoginResponse;
import com.WorkWave.JobPortal.DTO.RegisterRequest;
import com.WorkWave.JobPortal.Exception.UserNotFoundException;
import com.WorkWave.JobPortal.Model.User;
import com.WorkWave.JobPortal.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepo userRepo;
    public String Register(RegisterRequest request){
        if(userRepo.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already registered");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        userRepo.save(user);
        return "User Registered Successfully";
    }
    public LoginResponse login(LoginRequest request){
        User user = userRepo.findByEmail(request.getEmail()).orElseThrow(()->new UserNotFoundException("User Not Found"));
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }
        LoginResponse response = new LoginResponse();

        response.setToken("JWT will come later");
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }
}
