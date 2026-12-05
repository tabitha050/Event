package com.event.loginevent;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller 
public class loginController {
    @GetMapping("/")
    public String Home() {
        return "forward:/login.html";
    }
    
    
}
