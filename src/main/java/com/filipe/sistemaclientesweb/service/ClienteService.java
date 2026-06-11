package com.filipe.sistemaclientesweb.service;

import com.filipe.sistemaclientesweb.model.Cliente;
import com.filipe.sistemaclientesweb.repository.ClienteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public void excluir(String cpf) {
        repository.deleteById(cpf);
    }
}