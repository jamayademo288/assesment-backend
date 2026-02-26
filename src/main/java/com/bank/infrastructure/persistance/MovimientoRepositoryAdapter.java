package com.bank.infrastructure.persistence;

import com.bank.domain.model.Movimiento;
import com.bank.domain.repository.MovimientoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class MovimientoRepositoryAdapter implements MovimientoRepository {

    private final MovimientoJpaRepository jpa;

    public MovimientoRepositoryAdapter(MovimientoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Movimiento save(Movimiento movimiento) {
        return jpa.save(movimiento);
    }

    @Override
    public Optional<Movimiento> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<Movimiento> findAll() {
        return jpa.findAll();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public Double sumDebitosByCuentaAndFecha(Long cuentaId, LocalDate fecha) {
        return jpa.sumDebitosByCuentaAndFecha(cuentaId, fecha);
    }

    @Override
    public List<Movimiento> findByClienteId(Long clienteId) {
        return jpa.findByCuentaClienteId(clienteId);
    }
}