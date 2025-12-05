package modelo;

import java.time.LocalDate;

public class Medicamento extends Producto {
    private boolean requiereReceta;

    public Medicamento(String nombre, String dosis, LocalDate fechaVencimiento, boolean requiereReceta) {
        super(nombre, dosis, fechaVencimiento);
        this.requiereReceta = requiereReceta;
    }

    public boolean isRequiereReceta() {
        return requiereReceta;
    }

    public void setRequiereReceta(boolean requiereReceta) {
        this.requiereReceta = requiereReceta;
    }

    @Override
    public String toString() {
        return super.toString() + (requiereReceta ? " [Requiere receta]" : " [Venta libre]");
    }
}
