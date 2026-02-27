package org.example;

import java.util.*;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args){
        TaskDAO tdao = new TaskDAO();

        //create task 1
        Task task1 = new Task();
        task1.setTask("Learn Hibernate");
        task1.setDescription("Complete hibernate tutorial");

        TaskDTO createdTask1 = tdao.create(task1.getId());
        System.out.println(createdTask1);

        //create task 2
        Task task2 = new Task();
        task2.setTask("Build REST Api");
        task2.setDescription("Complete REST Api tutorial");
        TaskDTO createdTask2 = tdao.create(task2.getId());
        System.out.println(createdTask2);

        //read
        TaskDTO readTask = tdao.read(1L);
        System.out.println("Read:" + readTask);

        //update
        TaskDTO updatedTask = tdao.update(1L, "learn Advanced Hibernate", "Complete Advanced mapping");
        System.out.println("Updated: " + updatedTask);

        //getAll
        List<TaskDTO> allTasks = tdao.getAllTasks();
        for(TaskDTO dto : allTasks){
            System.out.println(dto);
        }

        //delete
        boolean deleted = tdao.delete(2L);
        System.out.println("Deleted: " + deleted);
    }
}