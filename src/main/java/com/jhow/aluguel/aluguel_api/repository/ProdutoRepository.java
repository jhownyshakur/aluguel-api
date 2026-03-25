package com.jhow.aluguel.aluguel_api.repository;

import com.jhow.aluguel.aluguel_api.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}