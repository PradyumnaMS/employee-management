package com.luv2code.springboot.demo.mycodeapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {
//    expose a "/" endpoint that will return the hello world
    @GetMapping("/")
    public String sayHello() {
        return "Hello World!";
    }
}
