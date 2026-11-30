package com.company.springbooturlshortener.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller //=> traditional web applications
//but if we want to send JSON response as return type => then RestController is used
//@RestController
public class HomeController {

//        return "    {\n" +
//                "        \"message\" : \"URL Shortener\"\n" +
//                "    }";


    @GetMapping
    public String home(Model model) {
        model.addAttribute("title", "URL Shortener - Thymeleaf");
        return "index";
    }

//    if we want to render json content

}
