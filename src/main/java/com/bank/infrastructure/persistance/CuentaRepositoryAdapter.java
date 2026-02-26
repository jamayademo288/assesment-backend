package com.bank.infrastructure.persistence;

import com.bank.domain.model.Cuenta;
import com.bank.domain.repository.CuentaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CuentaRepositoryAdapter implements CuentaRepository {

    private final CuentaJpaRepository jpa;

    public CuentaRepositoryAdapter(CuentaJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Cuenta save(Cuenta cuenta) {
        return jpa.save(cuenta);
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<Cuenta> findAll() {
        return jpa.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public List<Cuenta> findByClienteId(Long clienteId) {
        return jpa.findByClienteId(clienteId);
    }
}