
package com.example.springdata.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.springdata.models.Diretor;


public interface DiretorRepository extends JpaRepository<Diretor,Long>{

    List<Diretor> findByNomeStartingWith(String nome);
    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
Diretor findDiretorByIdWithFilmes(Long id);
}