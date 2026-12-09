package com.example.biblioteca.validador;

import com.example.biblioteca.entities.Autor;
import com.example.biblioteca.exceptions.RegistroDuplicadoException;
import com.example.biblioteca.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AutorValidador {

    private final AutorRepository autorRepository;

    public void validar(Autor autor) {
        if (existeAutorCadastrado(autor)) {
            throw new RegistroDuplicadoException("Autor já cadastrado");
        }
    }

    private boolean existeAutorCadastrado(Autor autor) {
        Optional<Autor> autorEncontrado = autorRepository
                .findByNomeAndDataNascimentoAndNacionalidade(
                        autor.getNome(),
                        autor.getDataNascimento(),
                        autor.getNacionalidade()
                );

        if (autorEncontrado.isEmpty()) {
            return false;
        }

        return autor.getId() == null
                || !autor.getId().equals(autorEncontrado.get().getId());
    }
}
