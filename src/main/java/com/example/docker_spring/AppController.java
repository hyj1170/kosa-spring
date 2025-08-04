package com.example.docker_spring;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class AppController {

    @GetMapping("/")
    public String home() {
        return "AI Agent!!";
    }
    
}
