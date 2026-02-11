package com.api.gestao_financas.exception;

public class EmailjaExisteException extends RuntimeException{

    public EmailjaExisteException(String email){
        super("este email já está associado a um usuario"+email);
    }

}
