package com.example.gestionprojetdemo.Controller;


import com.example.gestionprojetdemo.Entities.Projet;
import com.example.gestionprojetdemo.Services.ProjetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@CrossOrigin("*")
    public class ProjectController {

    @Autowired
    private ProjetService projetService;

        @PostMapping("/saveprojet")
        public Projet createProject(@RequestBody Projet projet) {
            return projetService.saveprojet(projet);
        }

        @GetMapping("/GetAll")
        public List<Projet> getAllProjets() {
            return projetService.GetAll();
        }


        @GetMapping("Getprojet/{id}")
    public Projet Getprojet(@PathVariable long id)
        {
            return projetService.GetprojetById(id);
        }
    }
