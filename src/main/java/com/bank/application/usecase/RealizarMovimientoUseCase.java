package com.bank.application.usecase;

import com.bank.domain.model.*;
import com.bank.domain.repository.CuentaRepository;
import com.bank.domain.repository.MovimientoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class RealizarMovimientoUseCase {

    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;

    public RealizarMovimientoUseCase(CuentaRepository cuentaRepository,
                                     MovimientoRepository movimientoRepository) {
        this.cuentaRepository = cuentaRepository;
        this.movimientoRepository = movimientoRepository;
    }

    @Transactional
    public Movimiento ejecutar(Long cuentaId,
                               TipoMovimiento tipo,
                               Double valor) {

        Cuenta cuenta = cuentaRepository.findById(cuentaId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        LocalDate hoy = LocalDate.now();

        if (tipo == TipoMovimiento.DEBITO) {

            if (cuenta.getSaldoDisponible() <= 0) {
                throw new RuntimeException("Saldo no disponible");
            }

            Double totalHoy = movimientoRepository
                    .sumDebitosByCuentaAndFecha(cuentaId, hoy);

            if (totalHoy + valor > 1000) {
                throw new RuntimeException("Cupo diario Excedido");
            }

            if (cuenta.getSaldoDisponible() < valor) {
                throw new RuntimeException("Saldo insuficiente");
            }

            cuenta.setSaldoDisponible(cuenta.getSaldoDisponible() - valor);
            valor = -valor;
        } else {
            cuenta.setSaldoDisponible(cuenta.getSaldoDisponible() + valor);
        }

        Movimiento movimiento = new Movimiento();
        movimiento.setFecha(hoy);
        movimiento.setTipoMovimiento(tipo);
        movimiento.setValor(valor);
        movimiento.setSaldo(cuenta.getSaldoDisponible());
        movimiento.setCuenta(cuenta);

        cuentaRepository.save(cuenta);

        return movimientoRepository.save(movimiento);
    }
}