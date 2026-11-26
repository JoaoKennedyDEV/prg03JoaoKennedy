/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;

/**
 *
 * @author kennedy
 */
public interface UsuarioIDao{
    Usuario save (Usuario usuario);
    void delete (Usuario usuario);
    Usuario update (Usuario usuario);
    Usuario findById(Long id);
    Usuario findByLogin(String login);
    List<Usuario> findAll();
    boolean existePorLogin(String login);
    List<Usuario> findByNome(String nome);
}
