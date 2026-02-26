package com.bank.application.usecase;

import com.bank.domain.model.Movimiento;
import com.bank.domain.repository.MovimientoRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.Base64;
import java.util.List;

@Service
public class ReporteUseCase {

    private final MovimientoRepository movimientoRepository;

    public ReporteUseCase(MovimientoRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    public List<Movimiento> generarReporte(LocalDate desde, LocalDate hasta) {

        return movimientoRepository.findAll()
                .stream()
                .filter(m -> !m.getFecha().isBefore(desde)
                        && !m.getFecha().isAfter(hasta))
                .toList();
    }

    public String generarPdfBase64(LocalDate desde, LocalDate hasta) throws Exception {

        List<Movimiento> movimientos = generarReporte(desde, hasta);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, baos);

        document.open();

        document.add(new Paragraph("Reporte Estado de Cuenta"));
        document.add(new Paragraph("Desde: " + desde + " Hasta: " + hasta));
        document.add(new Paragraph("----------------------------------------------------"));

        for (Movimiento m : movimientos) {
            document.add(new Paragraph(
                    m.getFecha() + " | " +
                            m.getTipoMovimiento() + " | " +
                            m.getValor() + " | Saldo: " +
                            m.getSaldo()
            ));
        }

        document.close();

        return Base64.getEncoder()
                .encodeToString(baos.toByteArray());
    }
}