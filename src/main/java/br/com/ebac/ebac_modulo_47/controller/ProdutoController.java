package br.com.ebac.ebac_modulo_47.controller;

import br.com.ebac.ebac_modulo_47.request.ProdutoRequest;
import br.com.ebac.ebac_modulo_47.response.ProdutoResponse;
import br.com.ebac.ebac_modulo_47.service.ProdutoService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/produto")
public class ProdutoController {
    private ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping("/listar-todos/page")
    public ResponseEntity<Page<ProdutoResponse>> listarTodosPage(@RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="2") int size, @RequestParam(defaultValue="nome") String ordenar, @RequestParam(defaultValue="asc") String modo) throws Exception {
        Page<ProdutoResponse> produtos = service.listarTodosPage(page, size, ordenar, modo);
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/listar-todos")
    public ResponseEntity<List<ProdutoResponse>> listarTodos() {
        List<ProdutoResponse> produtos = service.listarTodos();
        return ResponseEntity.ok(produtos);
    }

    @PostMapping("/criar")
    public ResponseEntity<Void> criar(@RequestBody ProdutoRequest request) {
        service.criarProduto(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<Object> listarId(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(service.listarPorId(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dado não encontrado.");
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletarId(@PathVariable Integer id) throws Exception {
        service.deletarPorId(id);

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/deletar-todos")
    public ResponseEntity<Void> deletarTodos() throws Exception {
        service.deletarTodos();

        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/testar")
    public void teste() {
        service.testar();
    }
}
