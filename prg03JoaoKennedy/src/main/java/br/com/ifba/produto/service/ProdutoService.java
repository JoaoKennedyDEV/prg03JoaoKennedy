/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.produto.service;

import br.com.ifba.infrastructure.exception.ErroDePersistenciaException;
import br.com.ifba.infrastructure.exception.NegocioException;
import br.com.ifba.produto.dao.CategoriaIDao;
import br.com.ifba.produto.dao.ProdutoIDao;
import br.com.ifba.produto.entity.Categoria;
import br.com.ifba.produto.entity.Produto;
import br.com.ifba.produto.validar.ValidarProduto;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

/**
 *
 * @author kennedy
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class ProdutoService implements ProdutoIService {

    private final ProdutoIDao dao;
    private final CategoriaIDao categoriaDao;

    @Override
    public Produto save(Produto produto) {
        if (produto == null) {
            throw new NegocioException("Dados do produto não informados");
        }
        if (!ValidarProduto.codigoValido(produto.getCodigo())) {
            throw new NegocioException("Código inválido: mínimo de 2 caracteres");
        }
        validarNomeEPreco(produto);
        produto.setCodigo(produto.getCodigo().trim());
        log.info("Salvando produto: {}", produto.getCodigo());

        try {
            if (dao.existsByCodigo(produto.getCodigo())) {
                throw new NegocioException("Já existe um produto com este código");
            }
            return dao.save(produto);
        } catch (DataAccessException e) {
            log.error("Erro de banco ao salvar produto", e);
            throw new ErroDePersistenciaException("Erro ao salvar o produto no banco de dados", e);
        }
    }

    @Override
    public Produto update(Produto produto) {
        if (produto == null) {
            throw new NegocioException("Dados do produto não informados");
        }
        validarNomeEPreco(produto);
        try {
            return dao.save(produto);
        } catch (DataAccessException e) {
            log.error("Erro de banco ao atualizar produto", e);
            throw new ErroDePersistenciaException("Erro ao atualizar o produto no banco de dados", e);
        }
    }

    // Regras comuns ao cadastro e a edicao
    private void validarNomeEPreco(Produto produto) {
        if (!ValidarProduto.nomeValido(produto.getNome())) {
            throw new NegocioException("Nome inválido: mínimo de 2 caracteres");
        }
        if (!ValidarProduto.precoValido(produto.getPreco())) {
            throw new NegocioException("O preço deve ser maior que zero");
        }
        produto.setNome(produto.getNome().trim());
        produto.setPreco(produto.getPreco().setScale(2, RoundingMode.HALF_UP));
    }

    @Override
    public void delete(Produto produto) {
        try {
            dao.delete(produto);
        } catch (DataAccessException e) {
            log.error("Erro de banco ao remover produto", e);
            throw new ErroDePersistenciaException(
                    "Não foi possível remover o produto. Ele pode já ter sido usado em uma venda.", e);
        }
    }

    @Override
    public Produto findById(Long id) {
        try {
            return dao.findById(id).orElse(null);
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao buscar o produto", e);
        }
    }

    @Override
    public Produto findByCodigo(String codigo) {
        try {
            return dao.findByCodigo(codigo);
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao buscar o produto", e);
        }
    }

    @Override
    public List<Produto> findAll() {
        try {
            return dao.findAll();
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao listar os produtos", e);
        }
    }

    @Override
    public List<Produto> findByNome(String nome) {
        try {
            return dao.findByNomeContainingIgnoreCase(nome);
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao buscar produtos pelo nome", e);
        }
    }

    @Override
    public List<Categoria> findAllCategorias() {
        try {
            return categoriaDao.findAllByOrderByNomeAsc();
        } catch (DataAccessException e) {
            throw new ErroDePersistenciaException("Erro ao listar as categorias", e);
        }
    }
}
