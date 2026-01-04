package com.projeto.paisesSpring.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.projeto.paisesSpring.pais.DadosDetalhes;
import com.projeto.paisesSpring.pais.DadosAtualizarPais;
import com.projeto.paisesSpring.pais.DadosListaPais;
import com.projeto.paisesSpring.pais.DadosPais;
import com.projeto.paisesSpring.pais.Pais;
import com.projeto.paisesSpring.pais.PaisRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("paises")
public class PaisesController {

    @Autowired
    private PaisRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhes> create( @Valid @RequestBody DadosPais dados, UriComponentsBuilder uriBuilder)
    {
        var pais = new Pais(dados);
        repository.save(pais);

        var uri = uriBuilder.path("paises/{id}").buildAndExpand(pais.getId()).toUri();

        return ResponseEntity.created(uri).body(new DadosDetalhes(pais));
    }

    @GetMapping
    public ResponseEntity<List<DadosListaPais>> read()
    {
        var list = repository.findAllByAtivoTrue().stream().map(DadosListaPais::new).toList();
        return ResponseEntity.ok(list);
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DadosDetalhes> update(@Valid @RequestBody DadosAtualizarPais dados)
    {
        var pais = repository.getReferenceById(dados.id());
        pais.atualizar(dados);

        return ResponseEntity.ok(new DadosDetalhes(pais));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("inativar/{id}")
    @Transactional
    public ResponseEntity<Void> inativar(@PathVariable Long id)
    {
        var pais = repository.getReferenceById(id);
        pais.inativar();

        return ResponseEntity.noContent().build();
    }

    @PutMapping("reativar/{id}")
    @Transactional
    public ResponseEntity<Void> reativar(@PathVariable Long id)
    {
        var pais = repository.getReferenceById(id);
        pais.reativar();

        return ResponseEntity.noContent().build();

    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhes> readById(@PathVariable Long id)
    {
        var pais = repository.getReferenceById(id);
        
        return ResponseEntity.ok(new DadosDetalhes(pais));
    }

}
