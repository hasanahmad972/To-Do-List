package com.example.demo;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.demo.entity.ToDo;
import com.example.demo.service.ToDoService;




@SpringBootApplication
public class ToDoListApplication implements CommandLineRunner {
    public final ToDoService s;
    private final ConfigurableApplicationContext context;
	public static void main(String[] args) {
		SpringApplication.run(ToDoListApplication.class, args);
	}
	public ToDoListApplication(ToDoService s,ConfigurableApplicationContext context) {
		this.s=s;
		 this.context = context;
	}
	@Override
	public void run(String... args) throws Exception {
	    Scanner in = new Scanner(System.in);

	    outer:
	    while (true) {
	        System.out.println("1.Add a task\n2.display a task with id\n3.update a task status\n4.delete a task by id\n5.show all tasks\n6.Exit");
	        System.out.println("Enter the option no: ");
	        int ch = in.nextInt();
	        in.nextLine(); // clear buffer

	        switch (ch) {
	            case 1:
	                System.out.println("Enter task: ");
	                String tasks = in.nextLine(); // ab yahan task sahi milega

	                System.out.println("Enter task completion status (true/false): ");
	                boolean b = in.nextBoolean();
	                in.nextLine(); // clear buffer

	                ToDo t = new ToDo();
	                t.setTask(tasks);
	                t.setIscompleted(b);
	                s.addtodolist(t);
	                break;

	            case 2:
	                System.out.println("Enter id: ");
	                int id = in.nextInt();
	                in.nextLine(); // clear buffer
	                ToDo t1 = s.show(id);
	                System.out.println(t1);
	                break;

	            case 3:
	                System.out.println("Enter id: ");
	                int id1 = in.nextInt();
	                in.nextLine(); // clear buffer

	                System.out.println("Enter status (true/false): ");
	                boolean IScompleted = in.nextBoolean();
	                in.nextLine(); // clear buffer

	                s.updatetodolist(id1, IScompleted);
	                break;

	            case 4:
	                System.out.println("Enter id: ");
	                int id2 = in.nextInt();
	                in.nextLine(); // clear buffer
	                s.deletetodolist(id2);
	                break;

	            case 5:
	                List<ToDo> l = s.getAllTasks();
	                for (ToDo h : l) {
	                    System.out.println(h);
	                }
	                break;

	            case 6:
	               
	                System.out.println("Shutting down Spring Boot application...");
	                SpringApplication.exit(context, () -> 0);
	                break outer;

	            default:
	                System.out.println("Enter valid choice");
	        }
	    }
	}

	
	
}
