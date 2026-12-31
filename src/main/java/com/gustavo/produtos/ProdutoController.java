package com.gustavo.produtos;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping("/produtos")
    public ResponseEntity<Produto> cadastrar(@Valid @RequestBody Produto produto) {
        return service.cadastrar(produto)
                .map(salvo -> ResponseEntity
                                .created(URI.create("/produtos/" + salvo.getCodigo()))
                                .body(salvo))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @GetMapping("/produtos")
    public List<Produto> listar() {
        return service.listar();
    }

    @GetMapping("/produtos/{codigo}")
    public ResponseEntity<Produto> buscar(@PathVariable Long codigo) {
        return ResponseEntity.of(service.buscar(codigo));
    }

    @PutMapping("/produtos/{codigo}")
    public ResponseEntity<Produto> alterar(@PathVariable Long codigo, @Valid @RequestBody Produto dados) {
        return service.alterar(codigo, dados)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @DeleteMapping({ "/produtos/{codigo}", "/produto/{codigo}" })
    public ResponseEntity<Void> excluir(@PathVariable Long codigo) {
        return service.excluir(codigo)
                ? ResponseEntity.ok().build()
                : ResponseEntity.badRequest().build();
    }
}
