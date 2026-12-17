/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.venda.dao;

import br.com.ifba.venda.entity.Venda;
import java.util.List;

/**
 *
 * @author kennedy
 */

public interface VendaIDao {
    Venda save(Venda venda);
    List<Venda> findAll();
}
