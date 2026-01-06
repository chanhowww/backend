package com.example.demo.controller;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Hello Spring Boot in VS Code!";
    }

    @PostMapping("/hello")
    public HashMap<String, Object> postMethodName() {

        String msg = "Hello Api Success";
        msg += "test code add";

        HashMap<String, Object> result = new HashMap<String, Object>();

        result.put("msg", msg);
        return result;
    }

}
