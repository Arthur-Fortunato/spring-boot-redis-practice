package com.ws.redis.redispractice.services;

import com.ws.redis.redispractice.entities.Produto;
import com.ws.redis.redispractice.repository.ProdutoRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {
    private ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Cacheable(value="produtos", key = "#id")
    public Produto buscarPorId(Long id) {
        System.out.println("BUSQUEI NO POSTGRES");
        return repository.findById(id).orElse(null);
    }

    public void salvar(Produto produto) {
         this.repository.save(produto);
    }

    @CacheEvict(value = "produtos", key = "#id")
    public void atualizar(Produto produto, Long id) {
        Produto produtoExiste = this.repository.findById(id).orElse(null);
        produtoExiste.setNome(produto.getNome());
        produtoExiste.setPreco(produto.getPreco());
        this.repository.save(produtoExiste);
    }
}
