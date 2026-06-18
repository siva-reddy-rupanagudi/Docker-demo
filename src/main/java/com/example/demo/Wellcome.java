package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Wellcome {
    @RequestMapping("/")
    String getMsg(){
        return "Welcome to the Page,Docker Working Good";
    }

}
