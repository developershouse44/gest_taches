package com.example.gestionprojetdemo.Entities;

import jakarta.persistence.*;

import java.util.Optional;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;


    @Enumerated(EnumType.STRING)
    private TaskStatut status;

    @ManyToOne
    @JoinColumn(name = "projet_id")
    private Projet projet;

    public Task() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatut getStatus() {
        return status;
    }

    public void setStatus(TaskStatut status) {
        this.status = status;
    }

    public Projet getProjet() {
        return projet;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
    }
}
