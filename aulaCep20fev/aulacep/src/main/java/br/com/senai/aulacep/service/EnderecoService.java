package br.com.senai.aulacep.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import br.com.senai.aulacep.entity.Endereco;
import br.com.senai.aulacep.repository.EnderecoRepository;

@Service
public class EnderecoService {
    @Autowired
    private EnderecoRepository repository;

    public Endereco buscar(String cep) throws HttpClientErrorException{
       var endereco = Optional.ofNullable(repository.findByCep(cep));
       if (endereco.isPresent()) {
        return endereco.get();
       } else {
        RestTemplate rs = new RestTemplate();
        String url = "http://viacep.com.br/ws/"+cep +"/json/";
        Optional<Endereco> enderecoViacep = Optional.ofNullable(rs.getForObject(url, Endereco.class));

            if (enderecoViacep.get().getCep() != null) {
                String cepSemTraco = enderecoViacep.get().getCep().replaceAll("-", "");
                enderecoViacep.get().setCep(cepSemTraco);
                return repository.save(enderecoViacep.get());
            } else {
                throw new HttpClientErrorException(HttpStatus.NOT_FOUND);
            }

        }
    }

}
