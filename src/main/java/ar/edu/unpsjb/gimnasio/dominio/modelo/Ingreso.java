package ar.edu.unpsjb.gimnasio.dominio.modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Ingreso {

    private int idSocio;
    private LocalDate fecha;
    private LocalTime hora;

    private Ingreso(int idSocio, LocalDate fecha, LocalTime hora) {
        this.idSocio = idSocio;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Fábrica estática usada por Socio (patrón Creador)
    public static Ingreso create(int idSocio, LocalDateTime fechaHora) {
        return new Ingreso(idSocio, fechaHora.toLocalDate(), fechaHora.toLocalTime());
    }

    public int getIdSocio() { return idSocio; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
}
