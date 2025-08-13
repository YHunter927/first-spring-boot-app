package com.example.firstTest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
public class GreetingController {

    //打招呼
    @GetMapping("/greeting")
    public String greeting(){
        return "This is your first Spring Boot application!";
    }

    //返回当前时间
    @GetMapping("/time")
    public String nowTime(){
        return new Date().toString();
    }

    //获取随机数
    @GetMapping("/random")
    public String randomNumber(){
        String randomNumber = String.valueOf(Math.random());
        return randomNumber;
    }



}
