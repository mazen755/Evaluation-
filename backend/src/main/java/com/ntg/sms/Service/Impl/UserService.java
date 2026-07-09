package com.ntg.sms.Service.Impl;


import com.ntg.sms.Entities.Dtos.Request.ChangePasswordRequest;
import com.ntg.sms.Entities.User;
import com.ntg.sms.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public String changePassword(ChangePasswordRequest request) {

        try {

            String email = SecurityContextHolder.getContext().getAuthentication().getName();

            User user = userRepository.findByEmail(email).orElse(null);

            if (user == null) {
                return "User Not Found";
            }


            if (user.getPassword() == null) {
                return "Current Password is Empty";
            }


            if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
                return "Current Password is Incorrect";
            }


            if (!request.getNewPassword().equals(request.getConfirmPassword())) {
                return "Passwords do not match";
            }


            user.setPassword(passwordEncoder.encode(request.getNewPassword()));


            userRepository.save(user);

            return "Password Changed Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}