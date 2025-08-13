package com.example.firstTest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    //建立一个“路由”的映射
    //当有人通过 GET 请求来访问我们的服务器的 /hello 这个路径的时候，就执行下面的 sayHello() 方法
    @GetMapping("/hello")
    public String sayHello(){
        // 方法返回的这个字符串，将直接作为响应内容发送给浏览器
        return "Hello,World! Welcome to the world of Spring Boot!";
    }
}
