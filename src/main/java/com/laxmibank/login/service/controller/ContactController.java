package com.laxmibank.login.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/login")
public class ContactController {

    @GetMapping("/contact")
    public String getContact(){
        return "here is contact details";
    }
}
