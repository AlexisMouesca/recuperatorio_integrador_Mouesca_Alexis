package modelo;

import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {

    private static final String NOMBRE_ARCHIVO = "productos.dat";

    public static ArrayList<Producto> leerProductos() {
        ArrayList<Producto> productos = new ArrayList<>();

        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            return productos; // si no existe, devolvemos lista vacía
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            productos = (ArrayList<Producto>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return productos;
    }

    public static void guardarProductos(ArrayList<Producto> productos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_ARCHIVO))) {
            oos.writeObject(productos);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }
}
