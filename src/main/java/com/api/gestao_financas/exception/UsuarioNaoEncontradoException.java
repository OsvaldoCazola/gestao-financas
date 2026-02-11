package com.api.gestao_financas.exception;

public class UsuarioNaoEncontradoException extends RuntimeException {

    public UsuarioNaoEncontradoException(Long id){
        super("usuario não encontrado com o id" + id);
    }

    public UsuarioNaoEncontradoException(String email){
        super("usuario não encontrado com o email" + email);
    }

}
