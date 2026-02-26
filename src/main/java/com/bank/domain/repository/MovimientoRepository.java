package com.bank.domain.repository;

import com.bank.domain.model.Movimiento;
import java.util.List;
import java.util.Optional;

public interface MovimientoRepository {

    Movimiento save(Movimiento movimiento);
    Optional<Movimiento> findById(Long id);
    List<Movimiento> findAll();
    void deleteById(Long id);
    Double sumDebitosByCuentaAndFecha(Long cuentaId, java.time.LocalDate fecha);
    List<Movimiento> findByClienteId(Long clienteId);
}