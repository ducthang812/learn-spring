package com.example.springstarthere.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController
{
    @PostMapping("/login")
    public String login() {
        return "login";
    }
}
