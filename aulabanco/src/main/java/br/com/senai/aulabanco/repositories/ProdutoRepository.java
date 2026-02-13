package br.com.senai.aulabanco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.aulabanco.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
