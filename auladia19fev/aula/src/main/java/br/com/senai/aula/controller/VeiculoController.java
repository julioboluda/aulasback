package br.com.senai.aula.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.aula.entity.Veiculo;
import br.com.senai.aula.repository.VeiculoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/veiculos")
public class VeiculoController {
    
    @Autowired
    private VeiculoRepository repository;

    @PostMapping
    public Veiculo inserir(@RequestBody Veiculo veiculo) {
           return repository.save(veiculo);
    }
}
