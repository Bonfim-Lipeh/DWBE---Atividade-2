package com.example.springdata;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.springdata.models.Diretor;
import com.example.springdata.models.Filme;
import com.example.springdata.repository.DiretorRepository;
import com.example.springdata.repository.FilmeRepository;

@SpringBootApplication
public class SpringdataApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringdataApplication.class, args);
    }

    @Bean
public CommandLineRunner init(
        @Autowired FilmeRepository filmeRepository,
        @Autowired DiretorRepository diretorRepository
) {
    return args -> {

        System.out.println("\n=== INSERINDO DIRETORES ===");

        Diretor d1 = new Diretor(null, "Steven Spielberg", null);
        Diretor d2 = new Diretor(null, "Christopher Nolan", null);

        d1 = diretorRepository.save(d1);
        d2 = diretorRepository.save(d2);

        System.out.println("\n=== INSERINDO FILMES ===");

        Filme f1 = new Filme(null, "De Volta para o Futuro", 127, d1);
        Filme f2 = new Filme(null, "E.T.", 115, d1);
        Filme f3 = new Filme(null, "Inception", 148, d2);

        filmeRepository.saveAll(List.of(f1, f2, f3));

        System.out.println("\n=== FILMES COM DURAÇÃO > 120 ===");
        filmeRepository.findByDuracaoGreaterThan(120)
                .forEach(f -> System.out.println(f.getTitulo()));

        System.out.println("\n=== FILMES COM DURAÇÃO <= 120 ===");
        filmeRepository.findByDuracaoLessThanEqual(120)
                .forEach(f -> System.out.println(f.getTitulo()));

        System.out.println("\n=== FILMES QUE COMEÇAM COM 'J' ===");
        filmeRepository.findByTituloStartingWith("J")
                .forEach(f -> System.out.println(f.getTitulo()));

        System.out.println("\n=== DIRETORES QUE COMEÇAM COM 'C' ===");
        diretorRepository.findByNomeStartingWith("C")
                .forEach(d -> System.out.println(d.getNome()));

        System.out.println("\n=== BUSCANDO DIRETOR COM FILMES ===");
        Diretor diretor = diretorRepository.findDiretorByIdWithFilmes(d1.getId());

        System.out.println("Diretor: " + diretor.getNome());
        diretor.getFilmes().forEach(f -> System.out.println(" - " + f.getTitulo()));
    };
}
}