package interfaz;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import modelo.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class MainController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtDosis;
    @FXML private TextField txtFecha;
    @FXML private ComboBox<String> comboTipo;
    @FXML private Label labelExtra;
    @FXML private TextField txtExtra;
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, String> colDosis;
    @FXML private TableColumn<Producto, String> colVencimiento;
    @FXML private TableColumn<Producto, String> colTipo;
    @FXML private TableColumn<Producto, String> colExtra;
    @FXML private Label lblMensaje;

    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        comboTipo.getItems().addAll("Medicamento", "Suplemento");
        comboTipo.setOnAction(e -> actualizarEtiquetaExtra());

        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colDosis.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDosis()));
        colVencimiento.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFechaVencimiento().toString()));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue() instanceof Medicamento ? "Medicamento" : "Suplemento"
        ));
        colExtra.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue() instanceof Medicamento ?
                        (((Medicamento) data.getValue()).isRequiereReceta() ? "Requiere receta" : "Venta libre") :
                        ((Suplemento) data.getValue()).getObjetivo()
        ));

        tablaProductos.setItems(listaProductos);

        // Cargar productos desde archivo
        listaProductos.addAll(GestorArchivos.leerProductos());
    }

    private void actualizarEtiquetaExtra() {
        String tipo = comboTipo.getValue();
        if ("Medicamento".equals(tipo)) {
            labelExtra.setText("¿Requiere receta? (true/false)");
        } else {
            labelExtra.setText("Objetivo");
        }
    }

    @FXML
    private void agregarProducto() {
        try {
            String nombre = txtNombre.getText();
            String dosis = txtDosis.getText();
            LocalDate fecha = LocalDate.parse(txtFecha.getText());
            String tipo = comboTipo.getValue();
            String extra = txtExtra.getText();

            if (nombre.isBlank() || dosis.isBlank() || tipo == null || extra.isBlank()) {
                throw new ValidacionException("Complete todos los campos");
            }

            Producto nuevo;
            if ("Medicamento".equals(tipo)) {
                boolean requiere = Boolean.parseBoolean(extra);
                nuevo = new Medicamento(nombre, dosis, fecha, requiere);
            } else {
                nuevo = new Suplemento(nombre, dosis, fecha, extra);
            }

            listaProductos.add(nuevo);
            GestorArchivos.guardarProductos(new ArrayList<>(listaProductos));
            limpiar();
            lblMensaje.setText("");

        } catch (ValidacionException ex) {
            lblMensaje.setText(ex.getMessage());
        } catch (Exception ex) {
            lblMensaje.setText("Error en los datos ingresados.");
        }
    }

    @FXML
    private void eliminarProducto() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            listaProductos.remove(seleccionado);
            GestorArchivos.guardarProductos(new ArrayList<>(listaProductos));
            lblMensaje.setText("");
        } else {
            lblMensaje.setText("Seleccione un producto para eliminar");
        }
    }

    @FXML
    private void modificarProducto() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensaje.setText("Seleccione un producto para modificar");
            return;
        }

        try {
            String nombre = txtNombre.getText();
            String dosis = txtDosis.getText();
            LocalDate fecha = LocalDate.parse(txtFecha.getText());
            String tipo = comboTipo.getValue();
            String extra = txtExtra.getText();

            if (nombre.isBlank() || dosis.isBlank() || tipo == null || extra.isBlank()) {
                throw new ValidacionException("Complete todos los campos");
            }

            seleccionado.setNombre(nombre);
            seleccionado.setDosis(dosis);
            seleccionado.setFechaVencimiento(fecha);

            if (seleccionado instanceof Medicamento) {
                ((Medicamento) seleccionado).setRequiereReceta(Boolean.parseBoolean(extra));
            } else if (seleccionado instanceof Suplemento) {
                ((Suplemento) seleccionado).setObjetivo(extra);
            }

            tablaProductos.refresh();
            GestorArchivos.guardarProductos(new ArrayList<>(listaProductos));
            lblMensaje.setText("");
            limpiar();

        } catch (ValidacionException ex) {
            lblMensaje.setText(ex.getMessage());
        } catch (Exception ex) {
            lblMensaje.setText("Error al modificar. Verifique los datos.");
        }
    }

    private void limpiar() {
        txtNombre.clear();
        txtDosis.clear();
        txtFecha.clear();
        txtExtra.clear();
        comboTipo.setValue(null);
    }
}
