package ar.edu.unpsjb.gimnasio.dominio.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Socio {

    private int id;
    private String nombre;
    private String apellido;
    private String dni;
    private EstadoSocio estado;
    private List<CertificadoMedico> certificados;
    private List<Plan> planes;

    public Socio(int id, String nombre, String apellido, String dni, EstadoSocio estado) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.estado = estado;
        this.certificados = new ArrayList<>();
        this.planes = new ArrayList<>();
    }

    public EstadoSocio getEstado() {
        return estado;
    }

    // Retorna true si existe al menos un certificado con fecha de vencimiento >= hoy
    public boolean certificadoVigente() {
        return certificados.stream().anyMatch(CertificadoMedico::estaVigente);
    }

    // TODO: calcular desde cuotas vencidas en el milestone de Cobro
    public BigDecimal getDeuda() {
        return BigDecimal.ZERO;
    }

    // Patrón Creador: Socio crea el Ingreso
    public Ingreso registrarIngreso(LocalDateTime fechaHora) {
        return Ingreso.create(this.id, fechaHora);
    }

    public void agregarCertificado(CertificadoMedico cert) {
        certificados.add(cert);
    }

    public void agregarPlan(Plan plan) {
        planes.add(plan);
    }

    public List<Plan> getPlanes() {
        return planes;
    }

    // RN-05: cobro de cuota exitoso → socio vuelve a ACTIVO
    public void actualizarEstado(EstadoSocio nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }
}
