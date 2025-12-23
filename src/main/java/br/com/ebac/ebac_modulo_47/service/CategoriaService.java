package br.com.ebac.ebac_modulo_47.service;

import br.com.ebac.ebac_modulo_47.entity.Categoria;
import br.com.ebac.ebac_modulo_47.repository.CategoriaRepository;
import br.com.ebac.ebac_modulo_47.request.CategoriaRequest;
import br.com.ebac.ebac_modulo_47.response.CategoriaResponse;
import br.com.ebac.ebac_modulo_47.response.ProdutoResponse;
import br.com.ebac.ebac_modulo_47.utils.ConvertToResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaService(final CategoriaRepository categoriaRepository) {
        this.repository = categoriaRepository;
    }

    public List<CategoriaResponse> listarTodos() {
        List<Categoria> categorias = repository.findAll();
        List<CategoriaResponse> response = new ArrayList<>();

        categorias.forEach(c -> response.add(ConvertToResponse.CategoriaToResponse(c)));

        return response;
    }

    public void criarCategoria(CategoriaRequest request) {
        Categoria c = new Categoria();
        c.setNome(request.getNome());
        c.setDescricao(request.getDescricao());

        repository.save(c);
    }

    public CategoriaResponse listarPorId(Integer id) throws Exception {
        Optional<Categoria> categoria = repository.findById(id);

        return ConvertToResponse.CategoriaToResponse(categoria.orElseThrow(() -> new Exception("Dado não encontrado.")));
    }

    public void deletarPorId(Integer id) throws Exception {
        repository.deleteById(id);
    }

    public void deletarTodos() throws Exception {
        repository.deleteAll();
    }

    public void testar() {
        Categoria categoria1 = new Categoria();
        categoria1.setNome("Eletrodomésticos");
        categoria1.setDescricao("Eletrodomésticos comuns");
        repository.save(categoria1);

        Categoria categoria2 = new Categoria();
        categoria2.setNome("Ferramentas");
        categoria2.setDescricao("Ferramentas comuns");
        repository.save(categoria2);
    }
}
