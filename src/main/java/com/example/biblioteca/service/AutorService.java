package com.example.biblioteca.service;

import com.example.biblioteca.entities.Autor;
import com.example.biblioteca.exceptions.AutorNaoEncontradoException;
import com.example.biblioteca.repository.AutorRepository;
import com.example.biblioteca.repository.specification.AutorSpecification;
import com.example.biblioteca.validador.AutorValidador;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import org.springframework.data.jpa.domain.Specification;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository repository;

    private final AutorValidador validador;

    private final AutorSpecification autorSpecification;

    //salvar
    public void salvarAutor(Autor autor){
        validador.validar(autor);
        repository.save(autor);
    }

    //deletar
    public void deletarAutor(Integer id){
        repository.deleteById(id);
    }

    //ler
    public Autor buscarPorId(Integer id){
        return repository.findById(id)
                .orElseThrow(() -> new AutorNaoEncontradoException("Autor nao encontrato"));
    }

    //ler
    public List<Autor> buscar(String nome, String nacionalidade) {
        Specification<Autor> spec = null;

        if (nome != null && !nome.isBlank()) {
            spec = autorSpecification.nomeContem(nome);
        }

        if (nacionalidade != null && !nacionalidade.isBlank()) {
            Specification<Autor> nacionalidadeSpec = autorSpecification.nacionalidadeContem(nacionalidade);
            spec = spec == null ? nacionalidadeSpec : spec.and(nacionalidadeSpec);
        }

        return spec == null ? repository.findAll() : repository.findAll(spec);
    }


    //atualizar
    public Autor atualizar(String nacionalidade, Integer id) {
        return repository.findById(id)
                .map(autorExistente -> {
                    autorExistente.setNacionalidade(nacionalidade);
                    return repository.save(autorExistente);
                })
                .orElseThrow(() -> new AutorNaoEncontradoException("Autor nao encontrado"));
    }
}
