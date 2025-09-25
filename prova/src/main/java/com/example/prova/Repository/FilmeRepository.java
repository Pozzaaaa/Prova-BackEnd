package com.example.prova.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.prova.Models.FIlme;

public interface FilmeRepository extends JpaRepository<FIlme, Long> {


List<FIlme> findByDuracaoGreaterThan(Integer duracao);

List<FIlme> findByDuracaoLessThanEqual(Integer duracao);

List<FIlme> findByNomeFilmeLike(String nomeFilme);

}
