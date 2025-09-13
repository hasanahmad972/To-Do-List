package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ToDo;
import com.example.demo.repository.ToDORepository;

@Service
public class ToDoServiceImpl implements ToDoService {
	@Autowired
	 private ToDORepository r;
	boolean status=false;
 

 @Override
 public boolean addtodolist(ToDo t) {
	
	try {
		r.save(t);
		status=true;
	}
	catch(Exception e) {
		status=false;
		e.printStackTrace();
	}
	return status;
 }
 @Override
 public ToDo show(int id) {
	Optional<ToDo> o= r.findById(id);
	if(o!=null) {
		return o.get();
	}
	throw new RuntimeException("Task not find with id: "+id+".");
 }



 @Override
 public boolean updatetodolist(int id,boolean Iscompleted) {
	 
	try {
		ToDo t=show(id);
		if(t!=null) {
			t.setIscompleted(Iscompleted);
			r.save(t);
			status=true;
		}
		
	}
	catch(Exception e){
		status=false;
		e.printStackTrace();
	}
	return status;
 }
 @Override
	public List<ToDo> getAllTasks() {
		
		return r.findAll();
	}
 @Override
 public void deletetodolist(int id) {
	r.deleteById(id);
	
 }






 
 
}
