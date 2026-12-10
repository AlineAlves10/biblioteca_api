package com.example.biblioteca.dtos.livroDtos;

import com.example.biblioteca.dtos.autorDtos.AutorResponse;

public record LivroResponse(Integer id,
                            String titulo,
                            Integer anoPublicacao,
                            Integer quantidade,
                            Integer autorId,
                            AutorResponse autor){
}
