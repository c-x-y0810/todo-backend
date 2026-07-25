package com.example.hello_demo.controller;

import com.example.hello_demo.common.Result;
import com.example.hello_demo.entity.Todo;
import com.example.hello_demo.service.TodoService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;
    //新增待办,userId从token取
    @PostMapping("/add")
    public Result addTodo(@RequestBody Todo todo, HttpServletRequest request){
        Long userId = (Long) request.getAttribute("userId");
        todoService.addTodo(userId.intValue(),todo.getTitle());
        return Result.ok(null);
    }
    //查询某用户的所有待办
    @GetMapping("/list")
    public Result getTodos(HttpServletRequest request) {  // 去掉 @RequestParam
        Long userId = (Long) request.getAttribute("userId");
        List<Todo> todos = todoService.getTodos(userId.intValue());
        return Result.ok(todos);
    }
    //标记完成
    @PutMapping("/complete")
    public Result completeTodo(@RequestParam Integer id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        todoService.completeTodo(id, userId.intValue());
        return Result.ok(null);
    }
    //删除
    @DeleteMapping("/delete")
    public Result deleteTodo(@RequestParam Integer id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        todoService.deleteTodo(id, userId.intValue());
        return Result.ok(null);
    }
}
