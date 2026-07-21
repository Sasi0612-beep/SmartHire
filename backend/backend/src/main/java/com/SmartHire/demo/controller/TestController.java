package com.SmartHire.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @RequestMapping("/test")


        @GetMapping
        public String test() {
            System.out.println("TEST API HIT");
            return "Working";

    }
}
