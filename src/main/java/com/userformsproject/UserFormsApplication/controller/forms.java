package com.userformsproject.UserFormsApplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class forms {

    @GetMapping("/ok")
    public String index(){
        return "index";
    }

    @PostMapping("/ragister")
    public String RForm(@ModelAttribute User user){
        System.out.println(user.toString());
        return "index";
    }
}
