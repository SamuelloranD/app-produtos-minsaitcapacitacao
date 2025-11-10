package br.com.fabreum.AppProdutos.service.dto;

import java.math.BigDecimal;

public record ProdutoCreateDTO(
        String codigoBarras,
        String nome,
        BigDecimal preco
) {}
