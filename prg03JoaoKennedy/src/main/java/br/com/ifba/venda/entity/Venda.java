/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.venda.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.*;

/**
 *
 * @author kennedy
 */

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "venda")
public class Venda extends PersistenceEntity {

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusVenda status;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;


    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<ItemVenda> itens = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pagamento_id")
    private Pagamento pagamento;

    public Venda(Usuario usuario) {
        this.usuario = usuario;
        this.dataHora = LocalDateTime.now();
        this.status = StatusVenda.EM_ANDAMENTO;
    }

    public List<ItemVenda> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public void adicionarItem(Produto produto, int quantidade) {
        exigirEmAndamento();
        if (produto == null) {
            throw new NegocioException("Selecione um produto");
        }
        if (quantidade <= 0) {
            throw new NegocioException("A quantidade deve ser maior que zero");
        }
        for (ItemVenda item : itens) {
            if (item.getProduto().equals(produto)) {
                item.somarQuantidade(quantidade);
                total = calcularTotal();
                return;
            }
        }
        itens.add(new ItemVenda(this, produto, quantidade));
        total = calcularTotal();
    }

    public void removerItem(ItemVenda item) {
        exigirEmAndamento();
        itens.remove(item);
        total = calcularTotal();
    }

    public BigDecimal calcularTotal() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemVenda item : itens) {
            soma = soma.add(item.getSubtotal());
        }
        return soma;
    }

    public void registrarPagamento(FormaPagamento forma, BigDecimal valorPago) {
        exigirEmAndamento();
        if (itens.isEmpty()) {
            throw new NegocioException("Adicione ao menos um produto antes de pagar");
        }
        if (forma == null) {
            throw new NegocioException("Informe a forma de pagamento");
        }
        if (forma.isAceitaTroco() && valorPago == null) {
            throw new NegocioException("Informe o valor pago");
        }
        BigDecimal totalVenda = calcularTotal();
        BigDecimal pago = forma.isAceitaTroco() ? valorPago : totalVenda;
        if (pago == null || pago.compareTo(totalVenda) < 0) {
            throw new NegocioException("O valor pago é menor que o total da venda");
        }
        this.pagamento = new Pagamento(forma, pago, pago.subtract(totalVenda));
    }

    public void finalizar() {
        exigirEmAndamento();
        if (pagamento == null) {
            throw new NegocioException("Informe o pagamento antes de finalizar a venda");
        }
        this.total = calcularTotal();
        this.status = StatusVenda.FINALIZADA;
    }

    private void exigirEmAndamento() {
        if (status != StatusVenda.EM_ANDAMENTO) {
            throw new NegocioException("A venda já foi finalizada");
        }
    }
}
