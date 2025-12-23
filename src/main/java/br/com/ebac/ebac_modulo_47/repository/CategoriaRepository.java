package br.com.ebac.ebac_modulo_47.repository;

import br.com.ebac.ebac_modulo_47.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

}
