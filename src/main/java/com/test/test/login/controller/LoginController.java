package com.test.test.login.controller;

import com.test.test.login.dto.request.LoginRequest;
import com.test.test.login.service.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class LoginController {
    private final LoginService loginService;

    @GetMapping("/login")
    public String loginPage(){
        return "login/login-page";
    }

    @PostMapping("/login")
    public String login(Model model, HttpServletRequest request, LoginRequest loginRequest){
        if(loginService.login(loginRequest, request))
            return "redirect:/home";
        else{
            model.addAttribute("message", "로그인에 실패하였습니다. 이메일과 패스워드를 확인해주세요.");
            return "login/login-page";
        }
    }


    @PostMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response){
        loginService.logout(request, response);

        return "redirect:/login";
    }

}
