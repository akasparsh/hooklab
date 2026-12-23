package com.hooklab.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PingController {

    @GetMapping("/ping")
    Map<String , String> ping(){
        return Map.of("Status", "ok");
    }
}
