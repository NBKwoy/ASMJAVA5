package com.poly.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AuthController {

    @RequestMapping("/auth/login")
    public String form() {
        // Trả về file login.html nằm trong thư mục templates/user/
        return "user/login"; 
    }
}
