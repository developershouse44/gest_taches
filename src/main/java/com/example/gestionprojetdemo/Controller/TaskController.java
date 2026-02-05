package com.example.gestionprojetdemo.Controller;

import com.example.gestionprojetdemo.Entities.Projet;
import com.example.gestionprojetdemo.Entities.Task;
import com.example.gestionprojetdemo.Entities.TaskStatut;
import com.example.gestionprojetdemo.Repository.TaskRepository;
import com.example.gestionprojetdemo.Services.ProjetService;
import com.example.gestionprojetdemo.Services.TaskServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/Tasks")
@CrossOrigin("*")
public class TaskController {


        @Autowired
        private TaskServices taskServices;
        @Autowired
        private TaskRepository taskRepository;
        @PostMapping("/saveTask/{projet_id}")
        public Task createTask(@PathVariable Long projet_id,@RequestBody Task task) {
            return taskServices.savetask(projet_id,task);
        }

        @GetMapping("/GetAll")
        public List<Task> getAllProjets() {
            return taskServices.GetAll();
        }

    // Get Tasks by Project
    @GetMapping("/getTasksByprojet/{projet_id}")
    public List<Task> getTasksByprojet(@PathVariable Long projet_id) {
        return taskServices.getTasksByProject(projet_id);
    }
    @PutMapping("/tasks/{taskId}/statut")
    public Task changeStatut(@PathVariable long taskId, @RequestParam TaskStatut statut)
    {
        //houni bch n7ot fel parametre statut
        return taskServices.updateStatus(taskId,statut);
    }
}
