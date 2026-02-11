package com.api.gestao_financas.service;

import com.api.gestao_financas.dto.requestDTO.UsuarioRequestDTO;
import com.api.gestao_financas.dto.responseDTO.UsuarioResponseDTO;

import java.util.List;

public interface UsuarioService {

    UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto);
    UsuarioResponseDTO buscarPorId(Long id);
    UsuarioResponseDTO buscarPorEmail(String email);
    UsuarioResponseDTO atualizarUsuario(UsuarioRequestDTO dto, Long id);
    void deletarUsuario(Long id);
    List<UsuarioResponseDTO> listarTodos();

}
