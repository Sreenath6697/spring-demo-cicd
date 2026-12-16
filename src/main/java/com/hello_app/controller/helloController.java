package com.hello_app.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {


    @GetMapping("/")
    String hello(String s){
        return "Hello Sreenath CI/CD Serving AWS EC2 with Auto Deploy..Hello Sreenath U did It";
    }

}
