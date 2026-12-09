package com.example.biblioteca.dtos.autorDtos;

import com.example.biblioteca.dtos.livroDtos.LivroResponse;

import java.time.LocalDate;
import java.util.List;

public record AutorResponse(String nome,
                            String nacionalidade,
                            LocalDate dataNascimento,
                            List<LivroResponse> livros) {
}
