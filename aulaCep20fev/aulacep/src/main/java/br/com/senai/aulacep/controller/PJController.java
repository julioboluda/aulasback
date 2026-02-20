package br.com.senai.aulacep.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.aulacep.entity.PJ;
import br.com.senai.aulacep.service.PJService;

@RestController
@RequestMapping("/pjs")
public class PJController {
    
    @Autowired
    private PJService service;

    @GetMapping("{cnpj}")
    public PJ buscar(@PathVariable String cnpj){
        return service.buscar(cnpj);
        }
    }
