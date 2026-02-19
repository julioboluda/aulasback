package br.com.senai.aula.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.aula.entity.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    
}
