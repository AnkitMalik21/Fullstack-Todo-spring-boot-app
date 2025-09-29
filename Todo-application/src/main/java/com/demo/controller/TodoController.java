package com.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.dto.TodoDto;
import com.demo.service.TodoService;

import lombok.AllArgsConstructor;

@CrossOrigin("*")
@RestController
@RequestMapping("api/todos")
@AllArgsConstructor
public class TodoController {
     private TodoService todoService;
     
     @PostMapping
     public ResponseEntity<TodoDto> addTodo(@RequestBody TodoDto todoDto){
    	 TodoDto savedTodo = todoService.addTodo(todoDto);
    	 return new ResponseEntity<>(savedTodo,HttpStatus.CREATED);
     }
     //getAllTodos
     @GetMapping
     public ResponseEntity<List<TodoDto>> getAllTodo(){
    	 List<TodoDto> todos = todoService.getAllTodo();
    	 return new ResponseEntity<>(todos,HttpStatus.OK);
     }
     //getTodo
     @GetMapping("/{id}")
     public ResponseEntity<TodoDto> getTodo(@PathVariable("id") Long todoId){
    	 TodoDto todoDto = todoService.getTodo(todoId);
    	 return ResponseEntity.ok(todoDto);
     }
     //updateTodo
     @PutMapping("{id}")
     public ResponseEntity<TodoDto>updateTodo(@PathVariable("id") Long todoId,
    		 @RequestBody TodoDto todoDto){
    	 TodoDto updatedTodo = todoService.updateTodo(todoDto, todoId);
    	 return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(updatedTodo);
     }
     //deleteTodo
     @DeleteMapping("{id}")
     public ResponseEntity<Void> deleteTodo(@PathVariable("id") Long todoId){
    	 todoService.deleteTodo(todoId);
         return new ResponseEntity<>(HttpStatus.NO_CONTENT);
     }
     //completeTodo
     @PatchMapping("{id}/complete")
     public ResponseEntity<TodoDto> completeTodo(@PathVariable("id") Long todoId){
    	 TodoDto updatedTodo = todoService.completeTodo(todoId);
    	 return ResponseEntity.ok(updatedTodo);
     }
     
     //inCompleteTodo
     @PatchMapping("{id}/in-complete")
     public ResponseEntity<TodoDto> inCompleteTodo(@PathVariable("id")Long todoId){
    	 TodoDto updatedTodo = todoService.inCompleteTodo(todoId);
    	 return  ResponseEntity.ok(updatedTodo);
     }
     
}
