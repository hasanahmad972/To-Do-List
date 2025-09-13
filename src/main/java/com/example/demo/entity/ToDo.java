package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table

public class ToDo {
	@Override
	public String toString() {
		return "ToDo [id=" + id + ", task=" + task + ", Iscompleted=" + Iscompleted + "]";
	}
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column
	private int id;
	@Column
	private String task;
	@Column
	private boolean Iscompleted;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTask() {
		return task;
	}
	public void setTask(String task) {
		this.task = task;
	}
	public boolean isIscompleted() {
		return Iscompleted;
	}
	public void setIscompleted(boolean iscompleted) {
		Iscompleted = iscompleted;
	}

}
