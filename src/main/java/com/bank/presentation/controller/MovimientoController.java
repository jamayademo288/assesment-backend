package com.bank.presentation.controller;

import com.bank.application.usecase.MovimientoUseCase;
import com.bank.application.usecase.RealizarMovimientoUseCase;
import com.bank.domain.model.Movimiento;
import com.bank.domain.model.TipoMovimiento;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final RealizarMovimientoUseCase realizarUseCase;
    private final MovimientoUseCase movimientoUseCase;

    public MovimientoController(RealizarMovimientoUseCase realizarUseCase,
                                MovimientoUseCase movimientoUseCase) {
        this.realizarUseCase = realizarUseCase;
        this.movimientoUseCase = movimientoUseCase;
    }

    @PostMapping("/{cuentaId}")
    public Movimiento realizar(@PathVariable Long cuentaId,
                               @RequestParam TipoMovimiento tipo,
                               @RequestParam Double valor) {
        return realizarUseCase.ejecutar(cuentaId, tipo, valor);
    }

    @GetMapping
    public List<Movimiento> listar() {
        return movimientoUseCase.listar();
    }

    @GetMapping("/{id}")
    public Movimiento obtener(@PathVariable Long id) {
        return movimientoUseCase.obtener(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        movimientoUseCase.eliminar(id);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<Movimiento> listarPorCliente(@PathVariable Long clienteId) {
        return movimientoUseCase.listarPorCliente(clienteId);
    }
}