package com.example.biblioteca.repository;

import com.example.biblioteca.entities.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Integer>, JpaSpecificationExecutor<Autor> {

    List<Autor> findByNomeAndNacionalidade(String nome, String nacionalidade);

    List<Autor> findByNome(String nome);

    List<Autor> findByNacionalidade(String nacionalidade);

    Optional<Autor> findByNomeAndDataNascimentoAndNacionalidade(String nome, LocalDate dataNascimento, String nacionalidade);
}