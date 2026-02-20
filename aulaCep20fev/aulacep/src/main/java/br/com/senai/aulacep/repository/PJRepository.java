package br.com.senai.aulacep.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.aulacep.entity.PJ;

public interface PJRepository extends JpaRepository<PJ, Long> {
    public PJ findByCnpj(String cnpj);
    
}