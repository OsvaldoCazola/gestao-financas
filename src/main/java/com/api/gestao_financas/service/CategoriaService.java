package com.api.gestao_financas.service;

import com.api.gestao_financas.dto.requestDTO.CategoriaRequestDTO;
import com.api.gestao_financas.dto.responseDTO.CategoriaResponseDTO;
import com.api.gestao_financas.entity.Categoria;

import java.util.List;

public interface CategoriaService {

    CategoriaResponseDTO criarCategoria(CategoriaRequestDTO dto);
    CategoriaResponseDTO atualizarCategoria(Long id, CategoriaRequestDTO dto);
    CategoriaResponseDTO buscarId(Long id);
    void deletarCategoria(Long id);
    List<CategoriaRequestDTO> listarTodos();

}
