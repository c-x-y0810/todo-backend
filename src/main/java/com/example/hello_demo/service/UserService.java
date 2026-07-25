package com.example.hello_demo.service;

import com.example.hello_demo.util.JwtUtil;
import com.example.hello_demo.entity.User;
import com.example.hello_demo.mapper.UserMapper;
import com.example.hello_demo.exception.BusinessException;
import com.example.hello_demo.util.RedisUtil;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private RedisUtil redisUtil;

    public void register(User user) {
        User existingUser = userMapper.findByUsername(user.getUsername());
        if (existingUser != null) {
            throw new BusinessException(400,"用户名已存在");
        }
        user.setPassword(BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));
        userMapper.insertUser(user);
    }

    public String login(User user) {
        User dbUser = userMapper.findByUsername(user.getUsername());
        if (dbUser == null || !BCrypt.checkpw(user.getPassword(), dbUser.getPassword())) {
            throw new BusinessException(401,"用户名或密码错误");
        }
        return jwtUtil.generateToken(dbUser.getId());
    }

    public User getUser(String username) {
        return userMapper.findByUsername(username);
    }
}