package com.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Todo;

public interface TodoRepository extends JpaRepository<Todo,Long>{

}
