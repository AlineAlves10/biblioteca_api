package com.example.biblioteca.mappers;


import com.example.biblioteca.dtos.livroDtos.LivroRequest;
import com.example.biblioteca.dtos.livroDtos.LivroResponse;
import com.example.biblioteca.entities.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring", uses = {AutorMapper.class})
public interface LivroMapper {

    Livro toEntity(LivroRequest request);

    @Mapping(target = "autorId", source = "autor.id")
    LivroResponse toResponse(Livro livro);
}
