package com.bank.infrastructure.persistence;

import com.bank.domain.model.Cliente;
import com.bank.domain.repository.ClienteRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ClienteRepositoryAdapter implements ClienteRepository {

    private final ClienteJpaRepository jpa;

    public ClienteRepositoryAdapter(ClienteJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Cliente save(Cliente cliente) {
        return jpa.save(cliente);
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<Cliente> findAll() {
        return jpa.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}