package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.ToDo;

public interface ToDoService {
	public boolean addtodolist(ToDo t);
	public ToDo show(int id);
	public boolean updatetodolist(int id,boolean Iscompleted);
	public void deletetodolist(int id);
	public List<ToDo> getAllTasks();
	}
