package ar.edu.unpsjb.gimnasio.dominio.modelo;

import java.math.BigDecimal;

public class Plan {

    private int id;
    private String nombre;
    private BigDecimal precio;
    private String vigencia;
    private boolean matricula;

    public Plan(int id, String nombre, BigDecimal precio, String vigencia, boolean matricula) {
        this.id        = id;
        this.nombre    = nombre;
        this.precio    = precio;
        this.vigencia  = vigencia;
        this.matricula = matricula;
    }

    // Subtotal base antes de descuentos y recargos
    public BigDecimal calcularSubTotal() {
        return precio;
    }

    // Asocia este plan al socio (colabora con Socio.agregarPlan)
    public void asignarPlan(Socio socio) {
        socio.agregarPlan(this);
    }

    public int getId()           { return id; }
    public String getNombre()    { return nombre; }
    public BigDecimal getPrecio(){ return precio; }
    public String getVigencia()  { return vigencia; }
    public boolean isMatricula() { return matricula; }
}
