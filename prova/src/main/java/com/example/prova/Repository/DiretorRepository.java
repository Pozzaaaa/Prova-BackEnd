package com.example.prova.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.prova.Models.Diretor;


public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    List<Diretor> findByNomeLike(String nome);

    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
    Diretor findByIdWithFilmes(Long id);

}
