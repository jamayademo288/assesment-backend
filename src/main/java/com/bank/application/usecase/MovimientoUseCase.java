package com.bank.application.usecase;

import com.bank.domain.model.Movimiento;
import com.bank.domain.repository.MovimientoRepository;
import com.bank.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientoUseCase {

    private final MovimientoRepository repository;
    private final ClienteRepository clienteRepository;

    public MovimientoUseCase(MovimientoRepository repository, ClienteRepository clienteRepository) {

        this.repository = repository;
        this.clienteRepository = clienteRepository;
    }

    public List<Movimiento> listar() {
        return repository.findAll();
    }

    public Movimiento obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movimiento no encontrado"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public List<Movimiento> listarPorCliente(Long clienteId) {

        clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return repository.findByClienteId(clienteId);
    }
}