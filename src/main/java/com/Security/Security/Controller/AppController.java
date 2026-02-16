package com.Security.Security.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
public class AppController {

    @GetMapping("/welcome")
    public String getMessage(){
        return "welcome to security application";
    }

    @GetMapping("/protected")
    @PreAuthorize("hasRole('ADMIN')")
    public String getProtectedMsg(){
        return "welcome to  protected path";
    }
}
