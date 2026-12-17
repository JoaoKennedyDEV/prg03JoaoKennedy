/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.venda.repository;

import br.com.ifba.venda.dao.FormaPagamentoIDao;
import br.com.ifba.venda.entity.FormaPagamento;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author kennedy
 */

public interface FormaPagamentoRepository extends JpaRepository<FormaPagamento, Long>, FormaPagamentoIDao {
}
