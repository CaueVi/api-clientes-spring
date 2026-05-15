package com.loja.clientes.service;

import com.loja.clientes.model.Clientes;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {

    private List<Clientes> clientes = new ArrayList<>();
    private Long nextId = 1L;

    //Retorna todos os clientes
    public List<Clientes> listar(){
        return clientes;
    }

    //Cria um novo cliente com ID gerado automaticamente
    public Clientes criar(Clientes c){
        c.setId(nextId++);
        clientes.add(c);
        return c;
    }

    //Busca de um cliente pelo id
    public Clientes buscarPorId(Long id){
        for (Clientes c : clientes) {
            if (c.getId().equals(id)){
                return c;
            }
        }
        return null;
    }

    //Remove um cliente pelo id, retorna true se removeu
    public boolean remover(Long id){
        return clientes.removeIf(c -> c.getId().equals(id));
    }

    //Atualiza dados de um cliente já existente
    public Clientes atualizar(Long id, Clientes novo){
        Clientes existente = buscarPorId(id);
        if (existente != null){
            existente.setNome(novo.getNome());
            existente.setEmail(novo.getEmail());
            existente.setIdade(novo.getIdade());
        }
        return existente;
    }
}
