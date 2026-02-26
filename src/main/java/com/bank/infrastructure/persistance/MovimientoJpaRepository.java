package com.bank.infrastructure.persistence;

import com.bank.domain.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface MovimientoJpaRepository extends JpaRepository<Movimiento, Long> {

    @Query("""
        SELECT COALESCE(SUM(ABS(m.valor)),0)
        FROM Movimiento m
        WHERE m.cuenta.id = :cuentaId
        AND m.fecha = :fecha
        AND m.tipoMovimiento = 'DEBITO'
    """)
    Double sumDebitosByCuentaAndFecha(@Param("cuentaId") Long cuentaId,
                                      @Param("fecha") LocalDate fecha);

    List<Movimiento> findByCuentaClienteId(Long clienteId);
}