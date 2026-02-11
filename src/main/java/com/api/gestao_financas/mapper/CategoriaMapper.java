package com.api.gestao_financas.mapper;

import com.api.gestao_financas.dto.requestDTO.CategoriaRequestDTO;
import com.api.gestao_financas.dto.responseDTO.CategoriaResponseDTO;
import com.api.gestao_financas.entity.Categoria;

public class CategoriaMapper {

    public static Categoria toEntity(CategoriaRequestDTO dto){

        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());

        return categoria;
    }

    public static CategoriaResponseDTO toResponseDTO(Categoria categoria){

        CategoriaResponseDTO dto = new CategoriaResponseDTO();
        dto.setNome(categoria.getNome());
        dto.setDescricao(categoria.getDescricao());

        return dto;
    }

}
