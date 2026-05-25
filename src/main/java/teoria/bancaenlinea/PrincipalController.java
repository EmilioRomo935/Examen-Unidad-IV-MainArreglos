package teoria.bancaenlinea;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

/**
 * Controlador principal de la aplicación de banca en línea.
 * 
 * Funciones principales:
 * - Mostrar información del usuario autenticado.
 * - Realizar depósitos y retiros.
 * - Validar operaciones bancarias.
 * - Mostrar saldo actualizado.
 * - Abrir la ventana de información de cuenta.
 * - Cerrar sesión y salir del sistema.
 * 
 * @author Leonardo, Emilio y Xavi
 */
public class PrincipalController {

    // =========================
    // COMPONENTES PRINCIPALES
    // =========================

    /**
     * Label que muestra el saldo actual.
     */
    @FXML
    private Label lblSaldo;

    /**
     * Label de bienvenida con el nombre del usuario.
     */
    @FXML
    private Label lblBienvenida;

    /**
     * Botón para realizar depósitos.
     */
    @FXML
    private Button btnDepositar;

    /**
     * Botón para realizar retiros.
     */
    @FXML
    private Button btnRetirar;

    /**
     * Botón para abrir la ventana "Mi Cuenta".
     */
    @FXML
    private Button btnMiCuenta;

    /**
     * Botón para salir del sistema.
     */
    @FXML
    private Button btnSalir;

    // =========================
    // PANEL DE TRANSACCIONES
    // =========================

    /**
     * Panel donde se realizan depósitos y retiros.
     */
    @FXML
    private Pane panelTransaccion;

    /**
     * Título dinámico del panel de operaciones.
     */
    @FXML
    private Label lblTituloOperacion;

    /**
     * Campo donde el usuario ingresa la cantidad.
     */
    @FXML
    private TextField txtCantidad;

    /**
     * Label utilizado para mostrar mensajes de error.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Label que muestra el límite permitido.
     */
    @FXML
    private Label lblMaximo;

    // =========================
    // VARIABLES
    // =========================

    /**
     * Cuenta actualmente autenticada.
     */
    private Cuenta cuentaActual;

    /**
     * Variable para identificar si la operación
     * actual es depósito o retiro.
     */
    private boolean esDeposito = true;

    /**
     * Límite máximo permitido para depósitos.
     */
    private static final double LIMITE_DEPOSITO = 1000000.00;

    // =========================
    // INITIALIZE
    // =========================

    /**
     * Método ejecutado automáticamente al cargar la vista.
     * 
     * Funciones:
     * - Obtener la cuenta actual.
     * - Mostrar nombre y saldo.
     * - Configurar validaciones.
     * - Ocultar panel de operaciones.
     */
    @FXML
    public void initialize() {

        // Obtener la cuenta autenticada
        cuentaActual = Banco.getCuentaActual();

        // Validar que exista una sesión activa
        if (cuentaActual == null) {

            lblBienvenida.setText("No hay sesión iniciada");
            lblSaldo.setText("$0.00");
            panelTransaccion.setVisible(false);

            return;
        }

        // Mostrar nombre del usuario
        lblBienvenida.setText("Bienvenido, "
                + cuentaActual.getNombre());

        // Mostrar saldo actual
        actualizarSaldo();

        // Ocultar panel al iniciar
        panelTransaccion.setVisible(false);

        // Limpiar mensajes
        lblMensaje.setText("");
        lblMensaje.setVisible(false);
        lblMensaje.setManaged(false);

        /**
         * Listener para validar que solo se ingresen números.
         * También oculta automáticamente mensajes de error.
         */
        txtCantidad.textProperty().addListener(
                (observable, oldValue, newValue) -> {

            // Permitir únicamente números y punto decimal
            if (!newValue.matches("\\d*(\\.\\d*)?")) {

                txtCantidad.setText(
                        newValue.replaceAll("[^\\d]", "")
                );
            }

            // Ocultar mensajes de error
            lblMensaje.setText("");
            lblMensaje.setVisible(false);
            lblMensaje.setManaged(false);
        });

        // Mostrar el límite correspondiente
        actualizarLimiteOperacion();
    }

    // =========================
    // ACTUALIZAR SALDO
    // =========================

    /**
     * Actualiza el saldo mostrado en pantalla.
     */
    private void actualizarSaldo() {

        lblSaldo.setText(
                String.format("$%,.2f",
                        cuentaActual.getSaldo())
        );
    }

    // =========================
    // MOSTRAR PANEL DEPÓSITO
    // =========================

    /**
     * Configura la interfaz para realizar depósitos.
     */
    @FXML
    private void onDepositarClick() {

        // Indicar que la operación es depósito
        esDeposito = true;

        // Configurar interfaz
        lblTituloOperacion.setText("Depositar Efectivo");

        // Limpiar datos
        txtCantidad.clear();
        lblMensaje.setText("");

        // Actualizar límite mostrado
        actualizarLimiteOperacion();

        // Mostrar panel
        panelTransaccion.setVisible(true);
    }

    // =========================
    // MOSTRAR PANEL RETIRO
    // =========================

    /**
     * Configura la interfaz para realizar retiros.
     */
    @FXML
    private void onRetirarClick() {

        // Indicar que la operación es retiro
        esDeposito = false;

        // Configurar interfaz
        lblTituloOperacion.setText("Retirar Efectivo");

        // Limpiar datos
        txtCantidad.clear();
        lblMensaje.setText("");

        // Mostrar saldo disponible
        actualizarLimiteOperacion();

        // Mostrar panel
        panelTransaccion.setVisible(true);
    }

    // =========================
    // CONFIRMAR OPERACIÓN
    // =========================

    /**
     * Ejecuta la operación bancaria seleccionada.
     * 
     * Validaciones:
     * - Cantidad mayor a cero.
     * - Límite máximo de depósito.
     * - Saldo suficiente para retiro.
     */
    @FXML
    private void onConfirmarClick() {

        try {

            // Obtener cantidad ingresada
            double cantidad =
                    Double.parseDouble(txtCantidad.getText());

            // Validar cantidad válida
            if (cantidad <= 0) {

                mostrarError("Ingresa una cantidad válida");
                return;
            }

            // Validar límite de depósito
            if (esDeposito
                    && cantidad > LIMITE_DEPOSITO) {

                mostrarError(
                        String.format(
                                "El depósito máximo permitido es de $%,.2f",
                                LIMITE_DEPOSITO
                        )
                );

                return;
            }

            boolean operacionExitosa;

            // Ejecutar depósito o retiro
            if (esDeposito) {

                operacionExitosa =
                        cuentaActual.depositar(cantidad);

            } else {

                operacionExitosa =
                        cuentaActual.retirar(cantidad);
            }

            // Validar saldo insuficiente
            if (!operacionExitosa) {

                mostrarError("Saldo insuficiente");
                return;
            }

            // Actualizar saldo
            actualizarSaldo();

            // Actualizar límite mostrado
            actualizarLimiteOperacion();

            // Limpiar mensajes
            lblMensaje.setVisible(false);
            lblMensaje.setManaged(false);
            lblMensaje.setText("");

            // Limpiar campo
            txtCantidad.clear();

            // Ocultar panel
            panelTransaccion.setVisible(false);

        } catch (NumberFormatException e) {

            // Error si el usuario no ingresa números válidos
            mostrarError("Solo se permiten números");
        }
    }

    // =========================
    // CANCELAR OPERACIÓN
    // =========================

    /**
     * Cancela la operación actual y limpia la interfaz.
     */
    @FXML
    private void onCancelarClick() {

        panelTransaccion.setVisible(false);

        txtCantidad.clear();

        lblMensaje.setText("");
        lblMensaje.setVisible(false);
        lblMensaje.setManaged(false);
    }

    // =========================
    // MI CUENTA
    // =========================

    /**
     * Abre la ventana con la información
     * de la cuenta del usuario.
     */
    @FXML
    private void onMiCuentaClick() {

        try {

            // Cargar vista FXML
            javafx.fxml.FXMLLoader fxmlLoader =
                    new javafx.fxml.FXMLLoader(
                            getClass().getResource(
                                    "cuenta-view.fxml"
                            )
                    );

            javafx.scene.Parent root =
                    fxmlLoader.load();

            // Crear nueva ventana
            javafx.stage.Stage stage =
                    new javafx.stage.Stage();

            // Configuración visual
            stage.initStyle(
                    javafx.stage.StageStyle.TRANSPARENT
            );

            // Bloquear interacción con ventana principal
            stage.initModality(
                    javafx.stage.Modality.APPLICATION_MODAL
            );

            // Crear escena
            javafx.scene.Scene scene =
                    new javafx.scene.Scene(root);

            scene.setFill(
                    javafx.scene.paint.Color.TRANSPARENT
            );

            stage.setScene(scene);

            // Mostrar ventana
            stage.showAndWait();

        } catch (IOException e) {

            System.out.println(
                    "No se pudo cargar la ventana de Mi Cuenta."
            );

            e.printStackTrace();
        }
    }

    // =========================
    // SALIR
    // =========================

    /**
     * Muestra una alerta de confirmación
     * antes de cerrar la aplicación.
     */
    @FXML
    private void onSalirClick() {

        // Crear alerta de confirmación
        Alert alerta =
                new Alert(Alert.AlertType.CONFIRMATION);

        alerta.setTitle("Confirmación");

        alerta.setHeaderText("Cerrar aplicación");

        alerta.setContentText(
                "¿Estás seguro de que deseas salir?"
        );

        // Esperar respuesta del usuario
        ButtonType resultado =
                alerta.showAndWait()
                        .orElse(ButtonType.CANCEL);

        // Si acepta, cerrar sesión y salir
        if (resultado == ButtonType.OK) {

            Banco.cerrarSesion();

            System.exit(0);
        }
    }

    // =========================
    // ACTUALIZAR LÍMITE
    // =========================

    /**
     * Actualiza el límite mostrado según
     * el tipo de operación.
     */
    private void actualizarLimiteOperacion() {

        if (esDeposito) {

            // Mostrar límite máximo permitido
            lblMaximo.setText(
                    String.format(
                            "Máximo: $%,.2f",
                            LIMITE_DEPOSITO
                    )
            );

        } else {

            // Mostrar saldo disponible
            lblMaximo.setText(
                    String.format(
                            "Máximo: $%,.2f",
                            cuentaActual.getSaldo()
                    )
            );
        }
    }

    // =========================
    // MOSTRAR ERROR
    // =========================

    /**
     * Muestra mensajes de error en pantalla.
     * 
     * @param mensaje Texto del error a mostrar.
     */
    private void mostrarError(String mensaje) {

        // Mostrar mensaje
        lblMensaje.setText(mensaje);

        // Hacer visible el Label
        lblMensaje.setVisible(true);

        // Reservar espacio en la interfaz
        lblMensaje.setManaged(true);

        // Seleccionar el texto del campo
        txtCantidad.requestFocus();
        txtCantidad.selectAll();
    }
}