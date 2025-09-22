package com.example.Revisao.Controller;

import com.example.Revisao.Model.Pessoa;
import com.example.Revisao.Repository.RepositoryPessoa;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoa")
public class ControllerPessoa {

    private RepositoryPessoa repositoryPessoa;

    public ControllerPessoa(RepositoryPessoa repositoryPessoa) {
        this.repositoryPessoa = repositoryPessoa;
    }

    @GetMapping
    public List<Pessoa>listarTodos(){
        return repositoryPessoa.findAll();
    }
    @PostMapping
    public ResponseEntity<Pessoa>salvar(@RequestBody Pessoa pessoa){
        repositoryPessoa.save(pessoa);
        return ResponseEntity.status(HttpStatus.CREATED).body(pessoa);
    }
}
