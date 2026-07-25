package com.example.hello_demo.mapper;

import com.example.hello_demo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO user (username, password, email) VALUES (#{username}, #{password}, #{email})")
    void insertUser(User user);
    @Select("SELECT * FROM user WHERE username =  #{username}")
    User findByUsername(String username);
}