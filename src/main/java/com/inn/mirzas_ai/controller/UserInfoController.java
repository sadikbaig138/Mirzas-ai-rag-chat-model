package com.inn.mirzas_ai.controller;

import com.inn.mirzas_ai.model.UserInfo;
import com.inn.mirzas_ai.service.UserInfoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/UserInfo")
public class UserInfoController {

    private final UserInfoService userInfoService;

    public UserInfoController(UserInfoService userInfoService) {
         this.userInfoService=userInfoService;
    }

    @GetMapping("getUserInfoByEmail")
    public UserInfo getUserInfoByEmail(@RequestParam("email") String email){
        return this.userInfoService.findByEmail(email);
    }

}
