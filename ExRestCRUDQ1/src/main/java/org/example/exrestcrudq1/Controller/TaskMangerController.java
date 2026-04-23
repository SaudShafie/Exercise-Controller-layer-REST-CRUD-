package org.example.exrestcrudq1.Controller;

import org.example.exrestcrudq1.ApiResponse.ApiResponse;
import org.example.exrestcrudq1.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task-manger")
public class TaskMangerController {
    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks() {
        return tasks;
    }
    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        tasks.add(task);
        return new ApiResponse("Done adding task");

    }
    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable int id,@RequestBody Task task){
        boolean isDone=false;
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId()==id){
                tasks.set(i,task);
                isDone=true;
            }
        }
        if (!isDone){
            return new ApiResponse("Task not found");
        }
        return new ApiResponse("Done updating");
    }
    @DeleteMapping("/delete-task/{id}")
    public ApiResponse deleteTask(@PathVariable int id){
        boolean isDone=false;
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId()==id){
                tasks.remove(i);
                isDone=true;
            }
        }
        if (!isDone){
            return new ApiResponse("Task not found");
        }
        return new ApiResponse("Done Deleting");

    }
    @PutMapping("/update-status/{id}")
    public ApiResponse updateStatus(@PathVariable int id){
        boolean isDone=false;
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId()==id){
                if (tasks.get(i).getStatus().equalsIgnoreCase("Done")){
                    tasks.get(i).setStatus("Not done");

                }else  {
                    tasks.get(i).setStatus("Done");

                }
                isDone=true;
            }
        }
        if (!isDone){
            return new ApiResponse("Task not found");
        }
        return new ApiResponse("Done updating status");
    }
    @GetMapping("/search-by-title/{title}")
    public ArrayList<Task> searchByTitle(@PathVariable String title){
        ArrayList<Task> n=new ArrayList<>();

        for (Task x: this.tasks){
            if (x.getTitle().equalsIgnoreCase(title)){
                n.add(x);

            }
        }

        return n;
    }

}
