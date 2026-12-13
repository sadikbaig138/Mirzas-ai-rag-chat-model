package com.inn.mirzas_ai.controller;

import com.inn.mirzas_ai.dto.AuthResponse;
import com.inn.mirzas_ai.dto.LoginAuthDTO;
import com.inn.mirzas_ai.dto.OtpNotificationDTO;
import com.inn.mirzas_ai.dto.UserDTO;
import com.inn.mirzas_ai.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginAuthDTO loginAUth) throws Exception {
        return this.authService.login(loginAUth.email(),loginAUth.password());
    }

    @PostMapping("createUser")
    public AuthResponse createUserInfo(@RequestBody UserDTO userDTO){
        return this.authService.createUserInfo(userDTO);
    }

    @PostMapping("/sendOtp")
    public ResponseEntity<String> sendOtp(@RequestBody UserDTO user){
        return this.authService.sendOtp(user);
    }

    @PostMapping("verifyOtp")
    public ResponseEntity<String> verifyOtp(@RequestBody OtpNotificationDTO otp) throws Exception {
        return this.authService.verifyOtp(otp);
    }
}
