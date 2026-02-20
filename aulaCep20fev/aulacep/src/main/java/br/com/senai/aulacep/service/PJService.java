package br.com.senai.aulacep.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;


import br.com.senai.aulacep.entity.PJ;

import br.com.senai.aulacep.repository.PJRepository;

@Service
public class PJService {
    @Autowired
    private PJRepository repository;

    public PJ buscar(String cnpj) throws HttpClientErrorException {
        var pj = Optional.ofNullable(repository.findByCnpj(cnpj));
        if (pj.isPresent()) {
            return pj.get();
        } else {
            RestTemplate rs = new RestTemplate();
            String url = "https://receitaws.com.br/v1/cnpj/" + cnpj;
            Optional<PJ> pjWs = Optional.ofNullable(rs.getForObject(url, PJ.class));

            if (pjWs.get().getCnpj() != null) {
                String cnpjSemTraco = pjWs.get().getCnpj().replaceAll("-", "");
                pjWs.get().setCnpj(cnpjSemTraco);
                return repository.save(pjWs.get());
            } else {
                throw new HttpClientErrorException(HttpStatus.NOT_FOUND);
            }

        }
    }

}




