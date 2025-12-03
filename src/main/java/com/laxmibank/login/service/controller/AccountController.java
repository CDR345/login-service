package com.laxmibank.login.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/login")
public class AccountController {


    @GetMapping("/account")
    public String getBalance(){
        return "here is your Balance £876489596.00";
    }

}
