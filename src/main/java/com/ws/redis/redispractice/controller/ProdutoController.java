package com.ws.redis.redispractice.controller;

import com.ws.redis.redispractice.entities.Produto;
import com.ws.redis.redispractice.services.ProdutoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return this.service.buscarPorId(id);
    }

    @PostMapping
    public void salvar(@RequestBody Produto produto) {
        this.service.salvar(produto);
    }

    @PutMapping("/{id}")
    public void atualizar(@RequestBody Produto produto, @PathVariable Long id) {
        this.service.atualizar(produto, id);
    }
}
