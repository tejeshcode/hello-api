package com.skill.hello_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("hello-api")
public class HelloController {

    @GetMapping("/hello/{name}")
    public String getHello(@PathVariable String name){
        return "Hello World!";
    }
}
