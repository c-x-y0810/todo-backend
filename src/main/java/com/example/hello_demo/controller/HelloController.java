package com.example.hello_demo.controller;

import com.example.hello_demo.common.Result;
import com.example.hello_demo.entity.User;
import com.example.hello_demo.service.UserService;
import com.example.hello_demo.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.hello_demo.util.RedisUtil;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;
@RestController
@RequestMapping("/user")
public class HelloController {

    @Autowired
    private UserService userService;
    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return "Hello, " + name + "!";
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.register(user);
        return Result.ok(null);
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user){
        String token = userService.login(user);
        return Result.ok(Map.of("token",token));
    }

    @GetMapping("/user")
    public Result getUser(@RequestParam String username) {
        User user = userService.getUser(username);
        return Result.ok(user);
    }
    @PostMapping("/logout")
    public Result logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            // token剩余有效期存入黑名单
            long expire = jwtUtil.getRemainingExpire(token);
            redisUtil.addToBlacklist(token, expire);
        }
        return Result.ok(null);
    }
}