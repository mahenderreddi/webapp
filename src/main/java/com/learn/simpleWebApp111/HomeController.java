package com.learn.simpleWebApp111;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/K")
    public String greet() {
        return "welcomeHHHH";
    }
@RequestMapping
    public String about() {
        return "its working";
    }
}
