/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.produto.validar;

import java.math.BigDecimal;

/**
 *
 * @author kennedy
 */

public class ValidarProduto {

    public static boolean codigoValido(String codigo) {
        return codigo != null && codigo.trim().length() >= 2;
    }

    public static boolean nomeValido(String nome) {
        return nome != null && nome.trim().length() >= 2;
    }

    public static boolean precoValido(BigDecimal preco) {
        return preco != null && preco.compareTo(BigDecimal.ZERO) > 0;
    }
}
