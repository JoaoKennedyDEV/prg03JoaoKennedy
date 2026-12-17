/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author kennedy
 */
public interface UsuarioIDao{
    Usuario save (Usuario usuario);
    void delete (Usuario usuario);
    Optional<Usuario> findById(Long id);
    Usuario findByLogin(String login);
    List<Usuario> findAll();
    boolean existsByLogin(String login);
    List<Usuario> findByPessoaNomeContainingIgnoreCase(String nome);
}
