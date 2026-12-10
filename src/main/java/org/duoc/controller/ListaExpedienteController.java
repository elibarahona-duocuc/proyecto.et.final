package org.duoc.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.duoc.dao.ExpedienteDAO;
import org.duoc.dao.ExpedienteDAOImpl;
import org.duoc.dao.PersistenciaException;
import org.duoc.model.ExpedienteMemoria;

public class ListaExpedienteController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<ExpedienteMemoria> tablaExpedientes;
    @FXML private TableColumn<ExpedienteMemoria, String> colCodigo;
    @FXML private TableColumn<ExpedienteMemoria, String> colComunidad;
    @FXML private TableColumn<ExpedienteMemoria, String> colTerritorio;
    @FXML private TableColumn<ExpedienteMemoria, Integer> colAnio;
    @FXML private TableColumn<ExpedienteMemoria, String> colEstado;
    @FXML private TableColumn<ExpedienteMemoria, Double> colCosto;
    @FXML private TextField txtEstadoEditar;
    @FXML private TextField txtCostoEditar;
    @FXML private Label lblMensaje;

    private final ExpedienteDAO expedienteDAO = new ExpedienteDAOImpl();
    private final ObservableList<ExpedienteMemoria> listaObservable = FXCollections.observableArrayList();
    private List<ExpedienteMemoria> cacheExpedientes = new ArrayList<>();

    @FXML
    public void initialize() {
        if (colCodigo != null) {
            colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo_bitacora"));
        }
        if (colComunidad != null) {
            colComunidad.setCellValueFactory(new PropertyValueFactory<>("comunidad_familia"));
        }
        if (colTerritorio != null) {
            colTerritorio.setCellValueFactory(new PropertyValueFactory<>("territorio"));
        }
        if (colAnio != null) {
            colAnio.setCellValueFactory(new PropertyValueFactory<>("anio_registro"));
        }
        if (colEstado != null) {
            colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        }
        if (colCosto != null) {
            colCosto.setCellValueFactory(new PropertyValueFactory<>("costo_estimado"));
        }

        cargarDatos();

        if (tablaExpedientes != null) {
            tablaExpedientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
                if (newSel != null) {
                    if (txtEstadoEditar != null) {
                        txtEstadoEditar.setText(newSel.getEstado());
                    }
                    if (txtCostoEditar != null) {
                        txtCostoEditar.setText(String.valueOf(newSel.getCosto_estimado()));
                    }
                } else {
                    if (txtEstadoEditar != null) {
                        txtEstadoEditar.clear();
                    }
                    if (txtCostoEditar != null) {
                        txtCostoEditar.clear();
                    }
                }
            });
        }

        if (txtBuscar != null) {
            txtBuscar.textProperty().addListener((obs, oldText, newText) -> filtrarTabla(newText));
        }
    }

    public void cargarDatos() {
        try {
            cacheExpedientes = expedienteDAO.obtenerTodos();
            filtrarTabla(txtBuscar != null ? txtBuscar.getText() : "");
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    private void filtrarTabla(String filtro) {
        if (tablaExpedientes == null) {
            return;
        }
        String texto = filtro == null ? "" : filtro.trim().toLowerCase();
        List<ExpedienteMemoria> filtrados = new ArrayList<>();

        for (ExpedienteMemoria exp : cacheExpedientes) {
            if (texto.isEmpty()
                    || exp.getCodigo_bitacora().toLowerCase().contains(texto)
                    || exp.getComunidad_familia().toLowerCase().contains(texto)
                    || exp.getTerritorio().toLowerCase().contains(texto)
                    || exp.getEstado().toLowerCase().contains(texto)) {
                filtrados.add(exp);
            }
        }

        listaObservable.setAll(filtrados);
        tablaExpedientes.setItems(listaObservable);
    }

    @FXML
    private void handleAvanzarEstado() {
        ExpedienteMemoria seleccionado = tablaExpedientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un expediente de la tabla para avanzar su estado.", true);
            return;
        }

        String estadoActual = seleccionado.getEstado();
        String siguienteEstado;

        if ("INGRESADO".equalsIgnoreCase(estadoActual)) {
            siguienteEstado = "EN_TRANSCRIPCION";
        } else if ("EN_TRANSCRIPCION".equalsIgnoreCase(estadoActual)) {
            siguienteEstado = "EN_VERIFICACION";
        } else if ("EN_VERIFICACION".equalsIgnoreCase(estadoActual)) {
            siguienteEstado = "FINALIZADO";
        } else {
            siguienteEstado = "FINALIZADO";
        }

        try {
            seleccionado.setEstado(siguienteEstado);
            expedienteDAO.actualizar(seleccionado);
            cargarDatos();
            if (txtEstadoEditar != null) {
                txtEstadoEditar.setText(siguienteEstado);
            }
            mostrarMensaje("Estado actualizado a " + siguienteEstado + ".", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    @FXML
    private void handleModificar() {
        ExpedienteMemoria seleccionado = tablaExpedientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un expediente de la tabla para modificar.", true);
            return;
        }

        try {
            if (txtEstadoEditar != null && !txtEstadoEditar.getText().isBlank()) {
                seleccionado.setEstado(txtEstadoEditar.getText());
            }
            if (txtCostoEditar != null && !txtCostoEditar.getText().isBlank()) {
                double nuevoCosto = Double.parseDouble(txtCostoEditar.getText().trim().replace(",", "."));
                seleccionado.setCosto_estimado(nuevoCosto);
            }
            expedienteDAO.actualizar(seleccionado);
            cargarDatos();
            mostrarMensaje("Expediente actualizado con éxito.", false);
        } catch (NumberFormatException e) {
            mostrarMensaje("El costo estimado debe ser un número válido.", true);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (PersistenciaException e) {
            mostrarMensaje(e.getMessage(), true);
        }
    }

    @FXML
    private void handleEliminar() {
        ExpedienteMemoria seleccionado = tablaExpedientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un expediente de la tabla para eliminar.", true);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar eliminación");
        alert.setHeaderText(null);
        alert.setContentText("¿Está seguro de eliminar el expediente '" + seleccionado.getCodigo_bitacora() + "'?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                expedienteDAO.eliminar(seleccionado.getId());
                cargarDatos();
                if (txtEstadoEditar != null) {
                    txtEstadoEditar.clear();
                }
                if (txtCostoEditar != null) {
                    txtCostoEditar.clear();
                }
                mostrarMensaje("Expediente eliminado con éxito.", false);
            } catch (PersistenciaException e) {
                mostrarMensaje(e.getMessage(), true);
            }
        }
    }

    @FXML
    private void handleAbrirNuevoExpediente(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/registro-expediente-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Registrar Expediente — MemoriaAustral1880");
            stage.show();
        } catch (IOException e) {
            mostrarMensaje("No fue posible abrir la vista de registro.", true);
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSalir() {
        System.exit(0);
    }

    private void mostrarMensaje(String texto, boolean esError) {
        if (lblMensaje != null) {
            if (esError) {
                lblMensaje.setStyle("-fx-text-fill: #DC2626;");
            } else {
                lblMensaje.setStyle("-fx-text-fill: #16A34A;");
            }
            lblMensaje.setText(texto);
        }
    }
}