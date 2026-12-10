package org.duoc.controller;

import java.io.IOException;
import java.net.URL;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.duoc.dao.ExpedienteDAO;
import org.duoc.dao.ExpedienteDAOImpl;
import org.duoc.dao.PersistenciaException;
import org.duoc.model.DespojoTerritorial;
import org.duoc.model.ExpedienteMemoria;
import org.duoc.model.GoletaMision;
import org.duoc.model.TestimonioSupervivencia;

public class RegistroExpedienteController {

    private static final double COSTO_BASE_REFERENCIA = 10000.0;

    @FXML private Label lblTituloForm;
    @FXML private ComboBox<String> cmbTipoExpediente;
    @FXML private TextField txtCodigoBitacora;
    @FXML private TextField txtTerritorio;
    @FXML private TextField txtComunidad;
    @FXML private TextField txtAnioRegistro;
    @FXML private TextField txtDistanciaKm;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtRutHistoriador;
    @FXML private TextField txtNombreHistoriador;
    @FXML private TextField txtEspecialidadHistoriador;
    @FXML private TextField txtCampoExtra1;
    @FXML private TextField txtCampoExtra2;
    @FXML private Label lblError;

    private final ExpedienteDAO expedienteDAO = new ExpedienteDAOImpl();

    @FXML
    public void initialize() {
        if (cmbTipoExpediente != null) {
            cmbTipoExpediente.setItems(FXCollections.observableArrayList(
                    DespojoTerritorial.TIPO,
                    TestimonioSupervivencia.TIPO,
                    GoletaMision.TIPO
            ));
            cmbTipoExpediente.getSelectionModel().selectFirst();
            cmbTipoExpediente.valueProperty().addListener((obs, oldVal, newVal) -> actualizarPlaceholders(newVal));
            actualizarPlaceholders(cmbTipoExpediente.getValue());
        }

        if (cmbEstado != null) {
            cmbEstado.setItems(FXCollections.observableArrayList(
                    "INGRESADO",
                    "EN_TRANSCRIPCION",
                    "EN_VERIFICACION",
                    "FINALIZADO"
            ));
            cmbEstado.getSelectionModel().selectFirst();
        }
    }

    private void actualizarPlaceholders(String tipo) {
        if (txtCampoExtra1 == null || txtCampoExtra2 == null) {
            return;
        }
        if (DespojoTerritorial.TIPO.equals(tipo)) {
            txtCampoExtra1.setPromptText("Lote o plano (campo_especifico_1)");
            txtCampoExtra2.setPromptText("Gravedad del impacto (gravedad_impacto)");
        } else if (TestimonioSupervivencia.TIPO.equals(tipo)) {
            txtCampoExtra1.setPromptText("Fuente oral (campo_especifico_1)");
            txtCampoExtra2.setPromptText("Lengua originaria (lengua_originaria)");
        } else {
            txtCampoExtra1.setPromptText("Embarcación (campo_especifico_1)");
            txtCampoExtra2.setPromptText("Puerto o canal (campo_especifico_2)");
        }
    }

    @FXML
    private void handleGuardar(ActionEvent event) {
        try {
            String tipo = DespojoTerritorial.TIPO;
            if (cmbTipoExpediente != null && cmbTipoExpediente.getValue() != null) {
                tipo = cmbTipoExpediente.getValue();
            }

            String codigo_bitacora = txtCodigoBitacora != null ? txtCodigoBitacora.getText() : "";
            String territorio = txtTerritorio != null ? txtTerritorio.getText() : "";
            String comunidad_familia = txtComunidad != null ? txtComunidad.getText() : "";

            String textoAnio = txtAnioRegistro != null ? txtAnioRegistro.getText().trim() : "";
            int anio_registro = Integer.parseInt(textoAnio);

            String textoDistancia = txtDistanciaKm != null ? txtDistanciaKm.getText().trim().replace(",", ".") : "";
            double distancia_km = Double.parseDouble(textoDistancia);

            String estado = "INGRESADO";
            if (cmbEstado != null && cmbEstado.getValue() != null) {
                estado = cmbEstado.getValue();
            }

            String rut_historiador = txtRutHistoriador != null ? txtRutHistoriador.getText() : "";
            String nombre_historiador = txtNombreHistoriador != null ? txtNombreHistoriador.getText() : "";
            String especialidad_historiador = txtEspecialidadHistoriador != null ? txtEspecialidadHistoriador.getText() : "";
            String extra1 = txtCampoExtra1 != null ? txtCampoExtra1.getText() : "";
            String extra2 = txtCampoExtra2 != null ? txtCampoExtra2.getText() : "";

            ExpedienteMemoria nuevoExpediente;
            if (TestimonioSupervivencia.TIPO.equals(tipo)) {
                nuevoExpediente = new TestimonioSupervivencia(
                        codigo_bitacora, territorio, comunidad_familia, anio_registro,
                        distancia_km, estado, COSTO_BASE_REFERENCIA, rut_historiador,
                        nombre_historiador, especialidad_historiador, extra1, extra2
                );
            } else if (GoletaMision.TIPO.equals(tipo)) {
                nuevoExpediente = new GoletaMision(
                        codigo_bitacora, territorio, comunidad_familia, anio_registro,
                        distancia_km, estado, COSTO_BASE_REFERENCIA, rut_historiador,
                        nombre_historiador, especialidad_historiador, extra1, extra2
                );
            } else {
                nuevoExpediente = new DespojoTerritorial(
                        codigo_bitacora, territorio, comunidad_familia, anio_registro,
                        distancia_km, estado, COSTO_BASE_REFERENCIA, rut_historiador,
                        nombre_historiador, especialidad_historiador, extra1, extra2
                );
            }

            nuevoExpediente.setCosto_estimado(nuevoExpediente.calcularValoracion());
            expedienteDAO.insertar(nuevoExpediente);

            limpiarCampos();
            mostrarError("¡Expediente '" + nuevoExpediente.getCodigo_bitacora() + "' guardado con éxito!", false);
            if (txtCodigoBitacora != null) {
                txtCodigoBitacora.requestFocus();
            }

        } catch (NumberFormatException e) {
            mostrarError("Verifica que el año y la distancia en km sean números válidos.", true);
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage(), true);
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage(), true);
        }
    }

    @FXML
    private void handleCancelar(ActionEvent event) {
        volverATabla(event);
    }

    private void volverATabla(ActionEvent event) {
        try {
            URL fxmlUrl = getClass().getResource("/view/principal-view.fxml");
            if (fxmlUrl == null) {
                mostrarError("No se encontró /view/principal-view.fxml en resources.", true);
                return;
            }
            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("MemoriaAustral1880 — Archivo Histórico y Memoria Indígena");
            stage.show();
        } catch (IOException e) {
            mostrarError("No fue posible volver a la vista principal.", true);
            e.printStackTrace();
        }
    }

    private void limpiarCampos() {
        if (txtCodigoBitacora != null) {
            txtCodigoBitacora.clear();
        }
        if (txtTerritorio != null) {
            txtTerritorio.clear();
        }
        if (txtComunidad != null) {
            txtComunidad.clear();
        }
        if (txtAnioRegistro != null) {
            txtAnioRegistro.clear();
        }
        if (txtDistanciaKm != null) {
            txtDistanciaKm.clear();
        }
        if (txtRutHistoriador != null) {
            txtRutHistoriador.clear();
        }
        if (txtNombreHistoriador != null) {
            txtNombreHistoriador.clear();
        }
        if (txtEspecialidadHistoriador != null) {
            txtEspecialidadHistoriador.clear();
        }
        if (txtCampoExtra1 != null) {
            txtCampoExtra1.clear();
        }
        if (txtCampoExtra2 != null) {
            txtCampoExtra2.clear();
        }
    }

    private void mostrarError(String mensaje, boolean esError) {
        if (lblError != null) {
            if (esError) {
                lblError.setStyle("-fx-text-fill: #DC2626;");
            } else {
                lblError.setStyle("-fx-text-fill: #16A34A;");
            }
            lblError.setText(mensaje);
        }
    }
}