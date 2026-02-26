package com.bank.application.usecase;

import com.bank.domain.model.Cuenta;
import com.bank.domain.model.Cliente;
import com.bank.domain.repository.CuentaRepository;
import com.bank.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaUseCase {

    private final CuentaRepository cuentaRepository;
    private final ClienteRepository clienteRepository;

    public CuentaUseCase(CuentaRepository cuentaRepository,
                         ClienteRepository clienteRepository) {
        this.cuentaRepository = cuentaRepository;
        this.clienteRepository = clienteRepository;
    }

    public Cuenta crear(Cuenta cuenta, Long clienteId) {

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cuenta.setCliente(cliente);
        cuenta.setSaldoDisponible(cuenta.getSaldoInicial());

        return cuentaRepository.save(cuenta);
    }

    public List<Cuenta> listar() {
        return cuentaRepository.findAll();
    }

    public Cuenta obtener(Long id) {
        return cuentaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
    }

    public Cuenta actualizar(Long id, Cuenta cuenta) {

        Cuenta existente = obtener(id);

        existente.setTipoCuenta(cuenta.getTipoCuenta());
        existente.setEstado(cuenta.getEstado());

        return cuentaRepository.save(existente);
    }

    public void eliminar(Long id) {
        cuentaRepository.deleteById(id);
    }

    public List<Cuenta> listarPorCliente(Long clienteId) {

        // Validar que el cliente exista (buena práctica)
        clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        return cuentaRepository.findByClienteId(clienteId);
    }
}