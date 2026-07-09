package com.ntg.sms.Controllers;

import com.ntg.sms.Entities.Dtos.Request.UpdateProfileRequest;
import com.ntg.sms.Entities.Dtos.Response.ProfileResponse;
import com.ntg.sms.Service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {
    private final ProfileService profileService;
    @GetMapping("/me")
    public ProfileResponse getMyProfile() {
        return profileService.getMyProfile();
    }
    @PutMapping("/me")
    public ProfileResponse updateMyProfile(
            @RequestBody UpdateProfileRequest request) {

        return profileService.updateMyProfile(request);
    }
}