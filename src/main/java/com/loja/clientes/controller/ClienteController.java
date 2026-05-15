package com.loja.clientes.controller;

import com.loja.clientes.model.Clientes;
import com.loja.clientes.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService service;

    //GET /clientes -> lista todos
    @GetMapping
    public List<Clientes> listar(){
        return service.listar();
    }

    //POST /clientes -> cria um cliente novo
    @PostMapping
    public ResponseEntity<Clientes> criar(@RequestBody Clientes c){
        Clientes criado = service.criar(c);
        return ResponseEntity.status(201).body(criado);
    }

    //GET /clientes/{id} -> busca um cliente pelo id
    @GetMapping("/{id}")
    public ResponseEntity<Clientes> buscarPorId(@PathVariable Long id) {
        Clientes c = service.buscarPorId(id);
        if (c == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(c);
    }

    //DELETE /clientes/{id} -> atualiza um cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id){
        boolean removido = service.remover(id);
        if (!removido){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    //PUT /clientes/{id} -> atualiza o cliente
    @PutMapping("/{id}")
    public ResponseEntity<Clientes> atualizar(@PathVariable Long id, @RequestBody Clientes novo){
        Clientes atualizado = service.atualizar(id, novo);
        if (atualizado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(atualizado);
    }
}
