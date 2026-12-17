/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.venda.dao;

import br.com.ifba.venda.entity.FormaPagamento;
import java.util.List;

/**
 *
 * @author kennedy
 */

public interface FormaPagamentoIDao {

    List<FormaPagamento> findAll();
}
