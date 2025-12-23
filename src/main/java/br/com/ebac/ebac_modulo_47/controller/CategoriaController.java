package br.com.ebac.ebac_modulo_47.controller;

import br.com.ebac.ebac_modulo_47.request.CategoriaRequest;
import br.com.ebac.ebac_modulo_47.response.CategoriaResponse;
import br.com.ebac.ebac_modulo_47.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/categoria")
public class CategoriaController {
    private CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping("/listar-todos")
    public ResponseEntity<List<CategoriaResponse>> listarTodos() {
        List<CategoriaResponse> categorias = service.listarTodos();
        return ResponseEntity.ok(categorias);
    }

    @PostMapping("/criar")
    public ResponseEntity<Void> criar(@RequestBody CategoriaRequest request) {
        service.criarCategoria(request);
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
