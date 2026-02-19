package br.com.senai.aula.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.aula.entity.Proprietario;
import br.com.senai.aula.repository.ProprietarioRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {
    
    @Autowired
    private ProprietarioRepository repository;

    @PostMapping
    public Proprietario inserir(@RequestBody Proprietario proprietario) {
         return repository.save(proprietario);
    }
    
}
