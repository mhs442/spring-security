package com.test.test.home.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Slf4j
public class HomeController {
    @GetMapping("/home")
    public String homePage(Model model){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        log.info("/home 접근 - 인증: {}, Principal: {}",
                auth != null ? auth.isAuthenticated() : "null",
                auth != null ? auth.getName() : "null");

        return "home/home-page";
    }
}
