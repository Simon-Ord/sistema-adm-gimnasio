package ar.edu.unpsjb.gimnasio.dominio.modelo;

import java.time.LocalDate;

public class CertificadoMedico {

    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;

    public CertificadoMedico(LocalDate fechaEmision, LocalDate fechaVencimiento) {
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVigente() {
        return !LocalDate.now().isAfter(fechaVencimiento);
    }

    public LocalDate getFechaEmision() { return fechaEmision; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
}
