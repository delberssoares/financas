package com.delberss.financas.dto;

import com.delberss.financas.model.Categoria;

public record CategoriaResponse(Long id, String nome) {
    public static CategoriaResponse de(Categoria categoria){
        return new CategoriaResponse(categoria.getId(), categoria.getNome());
    }
}
