package com.api.gestao_financas.service;

import com.api.gestao_financas.dto.requestDTO.UsuarioRequestDTO;
import com.api.gestao_financas.dto.responseDTO.UsuarioResponseDTO;
import com.api.gestao_financas.entity.Usuario;
import com.api.gestao_financas.exception.EmailjaExisteException;
import com.api.gestao_financas.exception.UsuarioNaoEncontradoException;
import com.api.gestao_financas.mapper.UsuarioMapper;
import com.api.gestao_financas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.api.gestao_financas.mapper.UsuarioMapper.toResponseDTO;

@Service
public class UsuarioServiceImpl implements UsuarioService  {

    private UsuarioRepository usuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto) {

        Usuario usuario = UsuarioMapper.toEntity(dto);

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new EmailjaExisteException(dto.getEmail());
        }

        Usuario saved = usuarioRepository.save(usuario);

        return toResponseDTO(saved);
    }


    @Override
    public UsuarioResponseDTO buscarPorId(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));

        return toResponseDTO(usuario);
    }

    @Override
    public UsuarioResponseDTO buscarPorEmail(String email) {

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(()-> new UsuarioNaoEncontradoException(email));
        return toResponseDTO(usuario);
    }

    @Override
    public UsuarioResponseDTO atualizarUsuario(UsuarioRequestDTO dto, Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(()-> new UsuarioNaoEncontradoException(id));

        usuario.setNome(dto.getNome());

        if(!dto.getEmail().equals(usuario.getEmail())){
            if(usuarioRepository.existsByEmail(dto.getEmail())){
                throw new EmailjaExisteException(dto.getEmail());
            }
            usuario.setEmail(dto.getEmail());
        }

        usuario.setSenha(dto.getSenha());

        Usuario atualizado = usuarioRepository.save(usuario);

        return UsuarioMapper.toResponseDTO(atualizado);

    }

    @Override
    public void deletarUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(()-> new UsuarioNaoEncontradoException(id));
        usuarioRepository.delete(usuario);
    }

    @Override
    public List<UsuarioResponseDTO> listarTodos() {

        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioMapper::toResponseDTO)
                .toList();

    }
}
