package com.demo.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.demo.dto.TodoDto;
import com.demo.model.Todo;
import com.demo.repository.TodoRepository;
import com.demo.service.TodoService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TodoServiceImpl implements TodoService{
	
	private TodoRepository todoRepository;
	private ModelMapper modelMapper;

	@Override
	public TodoDto addTodo(TodoDto todoDto) {
		Todo todo = modelMapper.map(todoDto, Todo.class);
		Todo savedTodo = todoRepository.save(todo);
		return modelMapper.map(savedTodo,TodoDto.class);
				
	}

	@Override
	public TodoDto getTodo(Long id) {
		Todo todo = todoRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Todo not found with id: "+id));
		return modelMapper.map(todo, TodoDto.class);
	}

	@Override
	public List<TodoDto> getAllTodo() {
		List<TodoDto> li = todoRepository.findAll()
				.stream()
				.map(todo->modelMapper.map(todo,TodoDto.class))
				.collect(Collectors.toList());		
		return li;
	}

	@Override
	public TodoDto updateTodo(TodoDto todoDto, Long id) {
		Todo todo = todoRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Todo not found with id: "+id));
		
		todo.setTitle(todoDto.getTitle());
		todo.setDescription(todoDto.getDescription());
		todo.setCompleted(todoDto.isCompleted());
		
		Todo updateTodo = todoRepository.save(todo);
		return modelMapper.map(updateTodo, TodoDto.class);
		
	}

	@Override
	public void deleteTodo(Long id) {
		todoRepository.findById(id)
		   .orElseThrow(()->new RuntimeException("Todo not found with id: "+id));
		
		todoRepository.deleteById(id);	
	}

	@Override
	public TodoDto completeTodo(Long id) {
		Todo todo = todoRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Todo not found with id: "+ id));
		todo.setCompleted(true);
		Todo updatedTodo = todoRepository.save(todo);
		return modelMapper.map(updatedTodo, TodoDto.class);
				
	}

	@Override
	public TodoDto inCompleteTodo(Long id) {
		Todo todo = todoRepository.findById(id)
				.orElseThrow(()->new RuntimeException("Todo not found with id: "+ id));
		todo.setCompleted(false);
		Todo updatedTodo = todoRepository.save(todo);
		return modelMapper.map(updatedTodo,TodoDto.class);
	}

}
