package com.RequestMapping.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Method;

@RestController
@RequestMapping("/programming")
public class RequestMappingController {
//    @GetMapping("/welcome")
    @RequestMapping(value ="/welcome",method = RequestMethod.GET)
    public String welcome(){
        return "WELCOME";
    }

//    @GetMapping("/java")
    @RequestMapping(value ="/java",method = RequestMethod.GET)
    public String welcomejava(){
        return "WELCOME-JAVA";
    }

//    @GetMapping("/python")
    @RequestMapping(value ="/python",method = RequestMethod.GET)

    public String welcomepython(){
        return "WELCOME-PYTHON";
    }
}
