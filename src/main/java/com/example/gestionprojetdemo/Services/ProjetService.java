package com.example.gestionprojetdemo.Services;

import com.example.gestionprojetdemo.Entities.Projet;
import com.example.gestionprojetdemo.Repository.ProjetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class ProjetService {
@Autowired
private ProjetRepository projetRepository;
     public ProjetService(ProjetRepository projetRepository)
         {
              this.projetRepository=projetRepository;
         }
public Projet saveprojet(Projet projet)
{
    this.projetRepository.save(projet);
    return projet;
}
public List<Projet> GetAll()
{
    return projetRepository.findAll();
}
public Projet GetprojetById(long id)
{
    return projetRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Project not found"));
}
}
