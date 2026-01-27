package com.example.gestionprojetdemo.Services;

import com.example.gestionprojetdemo.Entities.Projet;
import com.example.gestionprojetdemo.Repository.ProjetRepository;

import java.util.List;

public class ProjetService {
private ProjetRepository projetRepository;
     public ProjetService(ProjetRepository projetRepository)
         {
              this.projetRepository=projetRepository;
         }
public Projet saveprojet(Projet projet)
{
    return projetRepository.save(projet);
}
public List<Projet> GetAll()
{
    return projetRepository.findAll();
}
}
