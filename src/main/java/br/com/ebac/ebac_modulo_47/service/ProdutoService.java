package br.com.ebac.ebac_modulo_47.service;

import br.com.ebac.ebac_modulo_47.entity.Categoria;
import br.com.ebac.ebac_modulo_47.entity.Produto;
import br.com.ebac.ebac_modulo_47.repository.ProdutoRepository;
import br.com.ebac.ebac_modulo_47.request.ProdutoRequest;
import br.com.ebac.ebac_modulo_47.response.ProdutoResponse;
import br.com.ebac.ebac_modulo_47.utils.ConvertToResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(final ProdutoRepository produtoRepository) {
        this.repository = produtoRepository;
    }

    public List<ProdutoResponse> listarTodos() {
        List<Produto> produtos = repository.findAll();
        List<ProdutoResponse> response = new ArrayList<>();

        produtos.forEach(p -> response.add(ConvertToResponse.ProdutoToResponse(p)));

        return response;
    }

    public Page<ProdutoResponse> listarTodosPage(int page, int size, String ordenar, String modo) throws Exception {
        Pageable pageable;

        if (modo.equals("asc")) {
            pageable = PageRequest.of(page, size, Sort.by(ordenar).ascending());
        } else {
            pageable = PageRequest.of(page, size, Sort.by(ordenar).descending());
        }

        Page<Produto> produtos = repository.findAll(pageable);

        if (produtos.isEmpty()) {
            throw new Exception("Nenhum produto encontrado.");
        } else {
            return produtos.map(ConvertToResponse::ProdutoToResponse);
        }
    }

    public void criarProduto(ProdutoRequest request) {
        Produto p = new Produto();
        p.setNome(request.getNome());
        p.setDescricao(request.getDescricao());
        p.setPreco(request.getPreco());

        repository.save(p);
    }

    public ProdutoResponse listarPorId(Integer id) throws Exception {
        Optional<Produto> produto = repository.findById(id);

        return ConvertToResponse.ProdutoToResponse(produto.orElseThrow(() -> new Exception("Dado não encontrado.")));
    }

    public void deletarPorId(Integer id) throws Exception {
        repository.deleteById(id);
    }

    public void deletarTodos() throws Exception {
        repository.deleteAll();
    }

    public void testar() {


        Produto produto1 = new Produto();
        produto1.setNome("geladeira");
        produto1.setDescricao("geladeira comum");
        produto1.setPreco(2000.00);
        repository.save(produto1);

        Produto produto2 = new Produto();
        produto2.setNome("microondas");
        produto2.setDescricao("microondas comum");
        produto2.setPreco(3000.00);
        repository.save(produto2);

        Produto produto3 = new Produto();
        produto3.setNome("lava-roupas");
        produto3.setDescricao("lava-roupas comum");
        produto3.setPreco(3500.00);
        repository.save(produto3);

        List<Produto> produtos = repository.findAll();

        List<Produto> produtosNome = repository.findByNome("geladeira");

        repository.deleteById(3);
    }
}
