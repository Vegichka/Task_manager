package com.example.Task_manager;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public class TaskService {
    List<Task> tasks = new ArrayList<>(List.of(
            new Task(1L, "do the dishes", false),
            new Task(2L, "make your bed", true)
    ));

    public List<Task> getTasks(){
        return tasks;
    }

    public Task addTask(Task task){
        tasks.add(task);
        return task;
    }

    public void deleteTask(Long id){
        tasks.removeIf(task -> task.getId().equals(id));
    }

    public Task updateTask(Long id, Task updatedTask){
        for(Task task: tasks){
            if(task.getId().equals(id)){
                task.setTheTask(updatedTask.getTheTask());
                task.setCompleted(updatedTask.isCompleted());
                return task;
            }
        }
        return null;
    }
}
