package com.test.test.login.service;

import com.test.test.login.dto.UserDTO;
import com.test.test.login.dto.request.LoginRequest;
import com.test.test.login.entity.User;
import com.test.test.login.repository.LoginRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoginService implements UserDetailsService {
    private final LoginRepository loginRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public boolean login(LoginRequest loginRequest, HttpServletRequest request){
        UserDTO userDTO = loadUserByUsername(loginRequest.getEmail());

        if(bCryptPasswordEncoder.matches(loginRequest.getPassword(), userDTO.getPassword())){
            Authentication auth = new UsernamePasswordAuthenticationToken(
                    userDTO,
                    userDTO.getPassword(),
                    userDTO.getAuthorities()
            );

            SecurityContext context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(auth);
            SecurityContextHolder.setContext(context);

            HttpSession session = request.getSession(true);
            session.setAttribute(
                    HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                    context
            );
            return true;
        }
        else
            return false;
    }


    @Override
    public UserDTO loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = loginRepository
                .findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found"));

        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .password(user.getPassword())
                .username(user.getUsername())
                .age(user.getAge())
                .role(user.getRole())
                .build();
    }

    public void logout(HttpServletRequest request, HttpServletResponse response){
        // SecurityContext 정리
        SecurityContextHolder.clearContext();

        // 세션 무효화
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
    }
}
