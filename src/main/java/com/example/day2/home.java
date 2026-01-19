package com.example.day2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller  //render/return html file/UI
// @ResponseBody  //if we want only test as it is like here we want index as a text not want to open index.html so that's why we are using it
public class home {

    @GetMapping("/")

    public String hello(){
        return "index";  //we are returning index.html file and here we are using @Controller so that's  why its detecting html/UI file
    }

    @GetMapping("/about.html")
    public String about(){
        return "about";
    }

    @GetMapping("/contact.html")
    public String contact(){
        return "contact";
    }

}

