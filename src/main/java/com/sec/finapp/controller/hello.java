package com.sec.finapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {

    @GetMapping("/")
    public String hello(){
        return "Hello";
    }

    @GetMapping("/api/hello")
    public String hello2() {
        return "Hello authenticated user";
    }

}
