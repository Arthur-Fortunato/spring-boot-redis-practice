package com.ws.redis.redispractice.repository;

import com.ws.redis.redispractice.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
