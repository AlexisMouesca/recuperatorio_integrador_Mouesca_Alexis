package modelo;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Producto implements Serializable {
    private String nombre;
    private String dosis;
    private LocalDate fechaVencimiento;

    public Producto(String nombre, String dosis, LocalDate fechaVencimiento) {
        this.nombre = nombre;
        this.dosis = dosis;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDosis() {
        return dosis;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public String toString() {
        return nombre + " (" + dosis + ") - Vence: " + fechaVencimiento;
    }
}
