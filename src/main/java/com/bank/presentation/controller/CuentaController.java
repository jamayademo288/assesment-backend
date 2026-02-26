package com.bank.presentation.controller;

import com.bank.application.usecase.CuentaUseCase;
import com.bank.domain.model.Cuenta;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaUseCase useCase;

    public CuentaController(CuentaUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/{clienteId}")
    public Cuenta crear(@RequestBody Cuenta cuenta,
                        @PathVariable Long clienteId) {
        return useCase.crear(cuenta, clienteId);
    }

    @GetMapping
    public List<Cuenta> listar() {
        return useCase.listar();
    }

    @GetMapping("/{id}")
    public Cuenta obtener(@PathVariable Long id) {
        return useCase.obtener(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
    }

    @GetMapping("/cliente/{clienteId}") // 👈 nuevo endpoint
    public List<Cuenta> listarPorCliente(@PathVariable Long clienteId) {
        return useCase.listarPorCliente(clienteId);
    }
}