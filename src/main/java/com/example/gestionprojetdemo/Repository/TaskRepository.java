package com.example.gestionprojetdemo.Repository;

import com.example.gestionprojetdemo.Entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByProjet_Id(Long projet_id);
}
