package com.example.gestionprojetdemo.Services;

import com.example.gestionprojetdemo.Entities.Projet;
import com.example.gestionprojetdemo.Entities.Task;
import com.example.gestionprojetdemo.Entities.TaskStatut;
import com.example.gestionprojetdemo.Repository.ProjetRepository;
import com.example.gestionprojetdemo.Repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServices {

@Autowired
    private TaskRepository taskRepository;
    @Autowired
    private ProjetRepository projectRepository;

    public Task savetask(Long projet_id , Task task) {

        Projet projet = projectRepository.findById(projet_id)
                .orElseThrow(() -> new RuntimeException("Projet not found"));

        task.setProjet(projet);
        task.setStatus(TaskStatut.TODO);

        return taskRepository.save(task);
    }

    public List<Task> GetAll()
    {
        return taskRepository.findAll();
    }
    // Get Tasks by Project
    public List<Task> getTasksByProject(Long projet_id) {
        return taskRepository.findByProjet_Id(projet_id);
    }
    // Change Status
    public Task updateStatus(Long taskId, TaskStatut status) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        task.setStatus(status);
        return taskRepository.save(task);
    }
}
