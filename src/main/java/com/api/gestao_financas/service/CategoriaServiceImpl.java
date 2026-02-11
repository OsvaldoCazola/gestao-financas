package com.api.gestao_financas.service;

import com.api.gestao_financas.dto.requestDTO.CategoriaRequestDTO;
import com.api.gestao_financas.dto.responseDTO.CategoriaResponseDTO;

import java.util.List;

public class CategoriaServiceImpl implements CategoriaService{


    @Override
    public CategoriaResponseDTO criarCategoria(CategoriaRequestDTO dto) {
        return null;
    }

    @Override
    public CategoriaResponseDTO atualizarCategoria(Long id, CategoriaRequestDTO dto) {
        return null;
    }

    @Override
    public CategoriaResponseDTO buscarId(Long id) {
        return null;
    }

    @Override
    public void deletarCategoria(Long id) {

    }

    @Override
    public List<CategoriaRequestDTO> listarTodos() {
        return List.of();
    }
}
