package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class TaskDAO { // Data Access Object(DAO)

    private EntityManagerFactory emf;
    private EntityManager em;

    public TaskDAO(){
        this.emf = Persistence.createEntityManagerFactory("taskPU");
        this.em = emf.createEntityManager();
    }

    //CREATE - SAVE A NEW TASK TO DATABASE
//    public TaskDTO create(Task task){ //Data Transfer Object(DTO)
//        try{
//            em.getTransaction().begin();
//            em.persist(task);
//            em.getTransaction().commit();
//            System.out.println("Task created successfully with id: " + task.getId());
//            return convertToDTO(task);
//
//        } catch (Exception e){
//            em.getTransaction().rollback();
//            e.printStackTrace();
//            return null;
//        }
//    }

    public TaskDTO read(Long id){
        try {
            Task t1 = em.find(Task.class, id);
            if(t1 != null){
                return convertToDTO(t1);
            }
            return null;
        } catch(Exception e){
            System.out.println("Error reading task: "+e.getMessage());
            return null;
        }
    }

    public TaskDTO create(Long id){
        try {
            Task task = em.find(Task.class, id);
            if(task != null){
                System.out.println("task found with id:" + id);
                return convertToDTO(task);
            } else {
                System.out.println("Task not found with id:" + id);
                return null;
            }
        } catch(Exception e){
            System.out.println("Error reading null" + e.getMessage());
            return null;
        }
    }

    public TaskDTO update(Long id, String task, String description){
        try {
            em.getTransaction().begin();
            Task t = em.find(Task.class, id);
            if(t != null){
                t.setTask(task);
                t.setDescription(description);

                Task updatedTask = em.merge(t);
                em.getTransaction().commit();
                System.out.println("Task updated successfully with id: " + id);
                return convertToDTO(updatedTask);
            } else {
                em.getTransaction().rollback();
                System.out.println("Task not found with id: " + id);
                return null;
            }
        } catch(Exception e){
            System.out.println("Error reading null" + e.getMessage());
            return null;
        }
    }

    public boolean delete(Long id){
        try {
            em.getTransaction().begin();
            Task ts = em.find(Task.class, id);
            if(ts != null){
                em.remove(ts);
                em.getTransaction().commit();
                return true;
            }
            return false;
        } catch ( Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
            return false;
        }
    }

    public List<TaskDTO> getAllTasks(){
        List<TaskDTO> taskList = new ArrayList<>();
        try {
            String jpql = "SELECT t from Task t";
            List<Task> tasks = em.createQuery(jpql, Task.class).getResultList();

            for(Task tsk : tasks){
                taskList.add(convertToDTO(tsk));
            }

            System.out.println("Retrieved" + taskList.size() + "tasks from database");
            return taskList;
        } catch (Exception e){
            System.out.println("Error retrieving tasks" + e.getMessage());
            return taskList;
        }
    }

    private TaskDTO convertToDTO(Task task){
        return new TaskDTO(
                task.getId(),
                task.getTask(),
                task.getDescription()
        );
    }
}
