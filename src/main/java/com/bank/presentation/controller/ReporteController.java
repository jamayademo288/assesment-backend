package com.bank.presentation.controller;

import com.bank.application.usecase.ReporteUseCase;
import com.bank.domain.model.Movimiento;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteUseCase useCase;

    public ReporteController(ReporteUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping
    public List<Movimiento> reporteJson(
            @RequestParam String desde,
            @RequestParam String hasta) {

        return useCase.generarReporte(
                LocalDate.parse(desde),
                LocalDate.parse(hasta));
    }

    @GetMapping("/pdf")
    public String reportePdfBase64(
            @RequestParam String desde,
            @RequestParam String hasta) throws Exception {

        return useCase.generarPdfBase64(
                LocalDate.parse(desde),
                LocalDate.parse(hasta));
    }
}