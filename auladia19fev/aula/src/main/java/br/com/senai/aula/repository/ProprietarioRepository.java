package br.com.senai.aula.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senai.aula.entity.Proprietario;

public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {
    
}
