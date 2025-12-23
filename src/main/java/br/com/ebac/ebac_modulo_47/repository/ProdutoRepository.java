package br.com.ebac.ebac_modulo_47.repository;

import br.com.ebac.ebac_modulo_47.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
    List<Produto> findByNome(String nome);
    void deleteByNome(String nome);
}
