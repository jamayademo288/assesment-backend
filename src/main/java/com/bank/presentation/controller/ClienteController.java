package com.bank.presentation.controller;

import com.bank.application.usecase.ClienteUseCase;
import com.bank.domain.model.Cliente;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteUseCase useCase;

    public ClienteController(ClienteUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public Cliente crear(@RequestBody Cliente cliente) {
        return useCase.crear(cliente);
    }

    @GetMapping
    public List<Cliente> listar() {
        return useCase.listar();
    }

    @GetMapping("/{id}")
    public Cliente obtener(@PathVariable Long id) {
        return useCase.obtener(id);
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        return useCase.actualizar(id, cliente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        useCase.eliminar(id);
    }
}