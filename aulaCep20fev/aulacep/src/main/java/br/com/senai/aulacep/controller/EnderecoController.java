package br.com.senai.aulacep.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.aulacep.entity.Endereco;
import br.com.senai.aulacep.service.EnderecoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/enderecos")
public class EnderecoController {
    
    @Autowired
    private EnderecoService service;

    @GetMapping("{cep}")
    public Endereco buscar(@PathVariable String cep){
        return service.buscar(cep);
        }
    }
