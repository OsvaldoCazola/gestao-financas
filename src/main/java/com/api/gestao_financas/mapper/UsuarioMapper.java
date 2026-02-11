package com.api.gestao_financas.mapper;

import com.api.gestao_financas.dto.requestDTO.UsuarioRequestDTO;
import com.api.gestao_financas.dto.responseDTO.UsuarioResponseDTO;
import com.api.gestao_financas.entity.Usuario;

public class UsuarioMapper {

    public static Usuario toEntity(UsuarioRequestDTO dto){

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());

        return usuario;

    }

    public static UsuarioResponseDTO toResponseDTO(Usuario usuario){

        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNome(usuario.getNome());
        dto.setEmail(usuario.getEmail());

        return dto;

    }


}
