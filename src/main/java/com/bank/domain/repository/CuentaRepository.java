package com.bank.domain.repository;

import com.bank.domain.model.Cuenta;
import java.util.List;
import java.util.Optional;

public interface CuentaRepository {

    Cuenta save(Cuenta cuenta);
    Optional<Cuenta> findById(Long id);
    List<Cuenta> findAll();
    void deleteById(Long id);
    List<Cuenta> findByClienteId(Long clienteId);
}