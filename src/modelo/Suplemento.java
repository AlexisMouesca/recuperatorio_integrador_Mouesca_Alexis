package modelo;

import java.time.LocalDate;

public class Suplemento extends Producto {
    private String objetivo; // Ej: "Vitaminas", "Deportivo", etc.

    public Suplemento(String nombre, String dosis, LocalDate fechaVencimiento, String objetivo) {
        super(nombre, dosis, fechaVencimiento);
        this.objetivo = objetivo;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    @Override
    public String toString() {
        return super.toString() + " [Objetivo: " + objetivo + "]";
    }
}
