package br.com.senai.aulacep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.aulacep.entity.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
    public Endereco findByCep(String cep);    
 
}