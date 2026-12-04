/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.entity;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author kennedy
 */
@Slf4j
public class UsuarioAdmin extends Usuario{
    public UsuarioAdmin(Pessoa pessoa, String login, String senha) {
        super(pessoa, login, senha);
    }

    @Override
    public String getNivelAcesso() {
        return "ADMIN";
    }

    public void gerenciarUsuarios() {
        log.info("Acesso liberado ao painel de gerenciamento de usuários.");
    }
    
    @Override
    protected String mensagemDeBoasVindas(String login) {
        return "Acesso administrativo liberado: " + login;
    }
}
