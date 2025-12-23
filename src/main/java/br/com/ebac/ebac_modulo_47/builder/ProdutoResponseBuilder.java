package br.com.ebac.ebac_modulo_47.builder;

import br.com.ebac.ebac_modulo_47.response.ProdutoResponse;

public class ProdutoResponseBuilder {
    private Integer id;
    private String nome;
    private String descricao;
    private Double preco;

    public static ProdutoResponseBuilder create() {
        return new ProdutoResponseBuilder();
    }

    public ProdutoResponseBuilder id(Integer id) {
        this.id = id;
        return this;
    }

    public ProdutoResponseBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public ProdutoResponseBuilder descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public ProdutoResponseBuilder preco(Double preco) {
        this.preco = preco;
        return this;
    }

    public ProdutoResponse build() {
        ProdutoResponse produtoResponse = new ProdutoResponse();
        produtoResponse.setId(id);
        produtoResponse.setNome(nome);
        produtoResponse.setDescricao(descricao);
        produtoResponse.setPreco(preco);
        return produtoResponse;
    }
}
