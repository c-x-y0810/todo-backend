package com.example.hello_demo.service;

import com.example.hello_demo.entity.Todo;
import com.example.hello_demo.mapper.TodoMapper;
import com.example.hello_demo.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoMapper todoMapper;
    //新增待办
    public void addTodo(Integer userId,String title){
        Todo todo = new Todo();
        todo.setUserId(userId);
        todo.setTitle(title);
        todoMapper.insertTodo(todo);
    }
    //查询某用户的所有待办
    public List<Todo> getTodos(Integer userId){
        return todoMapper.getTodosByUserId(userId);
    }
    //标记完成
    public void completeTodo(Integer id,Integer userId){
        Todo todo = todoMapper.findById(id);
        if (todo==null) throw new BusinessException(404,"todo不存在");
        if (!todo.getUserId().equals(userId)) throw new BusinessException(403,"无权操作");
        todoMapper.completeTodo(id);
    }
    //删除
    public void deleteTodo(Integer id,Integer userId){
        Todo todo = todoMapper.findById(id);
        if (todo==null) throw new BusinessException(404,"todo不存在");
        if (!todo.getUserId().equals(userId)) throw new BusinessException(403,"无权操作");
        todoMapper.deleteTodo(id);
    }
}
