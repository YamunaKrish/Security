package com.Security.Security.Service;

import com.Security.Security.Config.JwtUtil;
import com.Security.Security.DTO.LoginRequestDto;
import com.Security.Security.DTO.UserRequestDto;
import com.Security.Security.Model.User;
import com.Security.Security.Repository.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserRepo userRepo;

    public void register(UserRequestDto userRequestDto){
        userRepo.findByUserName(userRequestDto.getUserName())
                .ifPresent(n -> {
                    throw new IllegalArgumentException("User already registered");
                });

        User u= new User();
        u.setUserName(userRequestDto.getUserName());
        u.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        u.setRole(userRequestDto.getRole());
        userRepo.save(u);

    }

    public String generateToken(LoginRequestDto loginRequestDto){
        userRepo.findByUserName(loginRequestDto.getUserName())
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
                        var authentication = authenticationManager.authenticate(
        new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                loginRequestDto.getUserName(),
                loginRequestDto.getPassword()
        )
);
        UserDetails principal = (UserDetails) authentication.getPrincipal();
        assert  principal != null;
        System.out.println("checked the authentication");
        return jwtUtil.generateToken(
                principal.getUsername(),
                principal.getAuthorities()
        );


    }

}
