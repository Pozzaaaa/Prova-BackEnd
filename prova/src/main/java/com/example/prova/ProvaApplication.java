package com.example.prova;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import com.example.prova.Models.FIlme;
import com.example.prova.Repository.FilmeRepository;
import com.example.prova.Repository.DiretorRepository;
import com.example.prova.Models.Diretor;

@SpringBootApplication
public class ProvaApplication {
@Bean
	public CommandLineRunner init(FilmeRepository repository, DiretorRepository diretorRepository) {
		
		return args -> {
			

			
			Diretor diretor1=diretorRepository.save(new Diretor(null, "Steven Spielberg", null));
			Diretor diretor2=diretorRepository.save(new Diretor(null, "Christopher Nolan", null));
			Diretor diretor3=diretorRepository.save(new Diretor(null, "Quentin Tarantino", null));

			FIlme filme1=repository.save(new FIlme(null, "E.T", 115, diretor1));
			FIlme filme2=repository.save(new FIlme(null, "A.I", 146, diretor1));
			FIlme filme3=repository.save(new FIlme(null, "Dunkirk", 106, diretor2));

			diretor1.setFilmes(java.util.Arrays.asList(filme1, filme2));
			diretor2.setFilmes(java.util.Arrays.asList(filme3));
			diretorRepository.save(diretor1);
			diretorRepository.save(diretor2);
			diretorRepository.save(diretor3);
			System.out.println("Diretores e filmes");
			diretorRepository.findAll().forEach(System.out::println);
			System.out.println("Filmes com duracao maior que 120 minutos");
			repository.findByDuracaoGreaterThan(120).forEach(System.out::println);
			System.out.println("Filmes com duracao menor ou igual a 120 minutos");
			repository.findByDuracaoLessThanEqual(120).forEach(System.out::println);
			System.out.println("Filmes com nome parecido com 'Dunkirk'");
			repository.findByNomeFilmeLike("%Dunkirk%").forEach(System.out::println);
			System.out.println("Diretores com nome parecido com 'Steven'");
			diretorRepository.findByNomeLike("%Steven%").forEach(System.out::println);
			



			

		};
	
	}

	public static void main(String[] args) {
		SpringApplication.run(ProvaApplication.class, args);
	}
}