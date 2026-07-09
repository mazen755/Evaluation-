package com.ntg.sms.Service;

import com.ntg.sms.Entities.Dtos.Request.UpdateProfileRequest;
import com.ntg.sms.Entities.Dtos.Response.ProfileResponse;

public interface ProfileService {
    ProfileResponse getMyProfile();
    ProfileResponse updateMyProfile(UpdateProfileRequest request);
}