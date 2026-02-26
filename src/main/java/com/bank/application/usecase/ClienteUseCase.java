package com.bank.application.usecase;

import com.bank.domain.model.Cliente;
import com.bank.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteUseCase {

    private final ClienteRepository repository;

    public ClienteUseCase(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente crear(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Cliente obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente actualizar(Long id, Cliente cliente) {
        Cliente existente = obtener(id);
        existente.setNombre(cliente.getNombre());
        existente.setDireccion(cliente.getDireccion());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}