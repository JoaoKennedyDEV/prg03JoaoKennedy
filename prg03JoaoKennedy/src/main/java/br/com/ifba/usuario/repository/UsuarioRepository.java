/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.Status;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author kennedy
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long>, UsuarioIDao{
    @Query("SELECT u FROM Usuario u WHERE u.status = :status " 
    + "AND LOWER(u.pessoa.nome) LIKE LOWER(CONCAT('%', :trecho, '%')) " 
    + "ORDER BY u.pessoa.nome")
    List<Usuario> buscarPorStatusENome(
            @Param("status") Status status,
            @Param("trecho") String trecho
    );
}
