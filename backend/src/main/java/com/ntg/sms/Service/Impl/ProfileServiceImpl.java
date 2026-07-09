package com.ntg.sms.Service.Impl;

import com.ntg.sms.Entities.Dtos.Request.UpdateProfileRequest;
import com.ntg.sms.Entities.Dtos.Response.ProfileResponse;
import com.ntg.sms.Entities.User;
import com.ntg.sms.Repositories.StudentRepository;
import com.ntg.sms.Repositories.UserRepository;
import com.ntg.sms.Security.AuthenticationService;
import com.ntg.sms.Service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final AuthenticationService authenticationService;

    @Override
    public ProfileResponse getMyProfile() {
        User user = authenticationService.getUser();
        return buildResponse(user);
    }

    @Override
    public ProfileResponse updateMyProfile(UpdateProfileRequest request) {
        User user = authenticationService.getUser();
        if (request.getFullName() != null && !request.getFullName().isBlank()) {
            String[] names = request.getFullName().trim().split(" ", 2);
            user.setFirstName(names[0]);
            if (names.length > 1) {
                user.setLastName(names[1]);
            }
        }

        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }

        if (request.getAddress() != null) {
            user.setAddress(request.getAddress());
        }

        if (request.getPhoneNumber() != null) {
            user.setPhoneNumber(request.getPhoneNumber());
        }

        User updatedUser = userRepository.save(user);

        return buildResponse(updatedUser);
    }

    private ProfileResponse buildResponse(User user) {
        return ProfileResponse.builder()
                .id(user.getId())
                .fullName(user.getFirstName() + " " + user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .address(user.getAddress())
                .role(user.getRole() != null ? user.getRole().getRoleName() : null)
                .createdAt(user.getCreatedAt())
                .yearsOfService(calculateYearsOfService(user.getCreatedAt()))
                .countStudents(studentRepository.count())
                .build();
    }

    private int calculateYearsOfService(LocalDateTime createdAt) {

        if (createdAt == null) {
            return 0;
        }

        return Period.between(
                createdAt.toLocalDate(),
                LocalDate.now()
        ).getYears();
    }
}