package com.baozi.baozi_store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.baozi_store.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}