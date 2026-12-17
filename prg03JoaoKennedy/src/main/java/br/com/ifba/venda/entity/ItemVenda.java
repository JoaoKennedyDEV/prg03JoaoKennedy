/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.venda.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.produto.entity.Produto;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.*;

/**
 *
 * @author kennedy
 */

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "item_venda")
public class ItemVenda extends PersistenceEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "venda_id")
    private Venda venda;

    @ManyToOne(optional = false)
    @JoinColumn(name = "produto_id")
    private Produto produto;

    @Column(nullable = false)
    private int quantidade;

    @Column(name = "preco_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoUnitario;

    public ItemVenda(Venda venda, Produto produto, int quantidade) {
        this.venda = venda;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.getPreco();
    }

    public void somarQuantidade(int adicional) {
        this.quantidade += adicional;
    }

    public BigDecimal getSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
