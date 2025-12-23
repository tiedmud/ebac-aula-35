package br.com.ebac.ebac_modulo_47.builder;

import br.com.ebac.ebac_modulo_47.response.CategoriaResponse;

public class CategoriaResponseBuilder {
    private Integer id;
    private String nome;
    private String descricao;

    public static CategoriaResponseBuilder create() {
        return new CategoriaResponseBuilder();
    }

    public CategoriaResponseBuilder id(Integer id) {
        this.id = id;
        return this;
    }

    public CategoriaResponseBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public CategoriaResponseBuilder descricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public CategoriaResponse build() {
        CategoriaResponse categoriaResponse = new CategoriaResponse();
        categoriaResponse.setId(id);
        categoriaResponse.setNome(nome);
        categoriaResponse.setDescricao(descricao);
        return categoriaResponse;
    }
}
