package com.example.gestionprojetdemo.Repository;

import com.example.gestionprojetdemo.Entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjetRepository extends JpaRepository<Projet,Long> {
}
