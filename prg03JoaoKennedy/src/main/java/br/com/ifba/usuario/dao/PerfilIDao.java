/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Perfil;
import java.util.List;

/**
 *
 * @author kennedy
 */

public interface PerfilIDao {

    Perfil findByNome(String nome);

    List<Perfil> findAll();
}
