package com.example.hello_demo.mapper;

import com.example.hello_demo.entity.Todo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TodoMapper {
    //新增一条待办
    @Insert("INSERT INTO todo(user_id,title) values(#{userId},#{title})")
    void insertTodo(Todo todo);
    //查询某个用户的所有待办
    @Select("Select * from todo where user_id = #{userId}")
    List<Todo> getTodosByUserId(Integer userId);
    //把某条待办标记为完成
    @Update("update todo set done = 1 where id = #{id}")
    void completeTodo(Integer id);
    //删除某条待办
    @Delete("delete from todo where id = #{id}")
    void deleteTodo(Integer id);
    @Select("select * from todo where id = #{id}")
    Todo findById(Integer id);
}
