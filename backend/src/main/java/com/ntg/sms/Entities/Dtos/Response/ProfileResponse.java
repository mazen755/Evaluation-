package com.ntg.sms.Entities.Dtos.Response;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
    private String role;
    private LocalDateTime createdAt;
    private int yearsOfService;
    private long countStudents;
}