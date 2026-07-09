package com.ntg.sms.Controllers;


import com.ntg.sms.Entities.Dtos.Request.ChangePasswordRequest;
import com.ntg.sms.Service.Impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request) {

        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity
                    .badRequest()
                    .body("كلمة المرور الجديدة غير متطابقة!");
        }

        String result = userService.changePassword(request);

        return ResponseEntity.ok(result);
    }
}