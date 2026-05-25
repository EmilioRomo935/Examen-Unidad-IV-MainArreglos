package teoria.bancaenlinea;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Controlador encargado de mostrar la información
 * de la cuenta bancaria del usuario autenticado.
 * 
 * Funciones principales:
 * - Mostrar nombre del cliente.
 * - Mostrar número de cuenta.
 * - Mostrar teléfono y correo.
 * - Mostrar fotografía del usuario.
 * - Permitir cerrar la ventana actual.
 * 
 * @author Leonardo, Emilio y Xavi
 */
public class CuentaController {

    /**
     * Etiqueta que muestra el nombre del usuario.
     */
    @FXML
    private Label lblNombre;

    /**
     * Etiqueta que muestra el número de cuenta.
     */
    @FXML
    private Label lblNumeroCuenta;

    /**
     * Etiqueta que muestra el número telefónico.
     */
    @FXML
    private Label lblTelefono;

    /**
     * Etiqueta que muestra el correo electrónico.
     */
    @FXML
    private Label lblCorreo;

    /**
     * Componente ImageView utilizado para mostrar
     * la fotografía del usuario.
     */
    @FXML
    private ImageView imgFoto;

    /**
     * Método que se ejecuta automáticamente
     * al cargar la vista FXML.
     * 
     * Funciones:
     * - Obtiene la cuenta actual desde la clase Banco.
     * - Carga los datos personales del usuario.
     * - Carga y muestra la imagen de perfil.
     */
    @FXML
    public void initialize() {

        // Obtiene la cuenta actualmente autenticada
        Cuenta cuenta = Banco.getCuentaActual();

        // Verifica que exista una cuenta activa
        if (cuenta != null) {

            // Muestra el nombre del usuario
            lblNombre.setText(cuenta.getNombre());

            // Muestra el número de cuenta
            lblNumeroCuenta.setText(cuenta.getNumeroCuenta());

            // Muestra el teléfono
            lblTelefono.setText(cuenta.getTelefono());

            // Muestra el correo electrónico
            lblCorreo.setText(cuenta.getEmail());

            // Carga la imagen desde los recursos del proyecto
            Image image = new Image(
                getClass().getResourceAsStream(cuenta.getFoto())
            );

            // Asigna la imagen al ImageView
            imgFoto.setImage(image);
        }
    }

    /**
     * Método ejecutado al presionar el botón cerrar.
     * 
     * Función:
     * - Obtiene la ventana actual donde ocurrió el evento.
     * - Cierra únicamente esa ventana.
     * 
     * @param event Evento generado por el botón presionado.
     */
    @FXML
    public void onCerrarClick(javafx.event.ActionEvent event) {

        // Obtiene el componente visual que generó el evento
        javafx.scene.Node source =
                (javafx.scene.Node) event.getSource();

        // Obtiene la ventana (Stage) donde está el componente
        javafx.stage.Stage stage =
                (javafx.stage.Stage) source.getScene().getWindow();

        // Cierra la ventana actual
        stage.close();
    }
}