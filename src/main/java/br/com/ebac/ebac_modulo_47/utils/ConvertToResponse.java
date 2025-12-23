package br.com.ebac.ebac_modulo_47.utils;

import br.com.ebac.ebac_modulo_47.builder.CategoriaResponseBuilder;
import br.com.ebac.ebac_modulo_47.builder.ProdutoResponseBuilder;
import br.com.ebac.ebac_modulo_47.controller.ProdutoController;
import br.com.ebac.ebac_modulo_47.entity.Categoria;
import br.com.ebac.ebac_modulo_47.entity.Produto;
import br.com.ebac.ebac_modulo_47.response.CategoriaResponse;
import br.com.ebac.ebac_modulo_47.response.ProdutoResponse;

public class ConvertToResponse {

    public static ProdutoResponse ProdutoToResponse(Produto p) {
        return
                ProdutoResponseBuilder.create()
                .id(p.getId())
                .nome(p.getNome())
                .descricao(p.getDescricao())
                .preco(p.getPreco()).build();
    }

    public static CategoriaResponse CategoriaToResponse(Categoria c) {
        return
                CategoriaResponseBuilder.create()
                        .id(c.getId())
                        .nome(c.getNome())
                        .descricao(c.getDescricao()).build();
    }
}
