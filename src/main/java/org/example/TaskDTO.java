package org.example;

public class TaskDTO {

    private Long id;
    private String task;
    private String description;

    public TaskDTO(){

    }

    public TaskDTO(Long id, String task, String description){
        this.id = id;
        this.task = task;
        this.description = description;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }

    public void setTask(String task){
        this.task = task;
    }

    public String getTask(){
        return task;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public String toString(){
        return "TaskDTO{" +
                "id = " + id +
                "task = " + task +
                "description = " + description + '\'' +
                '}';
    }
}
