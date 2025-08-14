package com.naarith.spring_security6.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String greeting(HttpServletRequest request) {
        return "Hello world! "+request.getSession().getId();
    }
}
