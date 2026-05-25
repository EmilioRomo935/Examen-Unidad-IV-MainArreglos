package teoria.bancaenlinea;

import java.io.IOException;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.Pane;

/**
 * Controlador encargado de gestionar el inicio de sesión
 * de la aplicación de banca en línea.
 * 
 * Funciones principales:
 * - Validar campos de usuario y contraseña.
 * - Mostrar mensajes de error.
 * - Autenticar usuarios mediante la clase Banco.
 * - Abrir la ventana principal del sistema.
 * 
 * @author Leonardo, Emilio y Xavi
 */
public class LoginController {

    /**
     * Campo de texto donde el usuario ingresa su nombre de usuario.
     */
    @FXML
    private TextField txtUsuario;

    /**
     * Campo de contraseña donde el usuario ingresa su clave.
     */
    @FXML
    private PasswordField txtPassword;

    /**
     * Etiqueta utilizada para mostrar mensajes
     * de validación o errores de autenticación.
     */
    @FXML
    private Label lblMensaje;

    /**
     * Botón encargado de ejecutar el inicio de sesión.
     */
    @FXML
    private Button btnLogin;

    /**
     * Panel principal del login.
     * Se utiliza para asignar el foco inicial.
     */
    @FXML
    private Pane loginRoot;

    /**
     * Método que se ejecuta automáticamente al cargar
     * la interfaz FXML.
     * 
     * Funciones:
     * - Ocultar el mensaje de error al iniciar.
     * - Limpiar mensajes cuando el usuario escriba.
     * - Asignar el foco inicial al panel principal.
     */
    @FXML
    public void initialize() {

        // Oculta el mensaje al iniciar la aplicación
        lblMensaje.setVisible(false);
        lblMensaje.setText("");

        // Listener para el campo usuario
        // Limpia el mensaje cuando el usuario escribe
        txtUsuario.textProperty().addListener((obs, oldText, newText) -> {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        });

        // Listener para el campo contraseña
        // Limpia el mensaje cuando el usuario escribe
        txtPassword.textProperty().addListener((obs, oldText, newText) -> {
            lblMensaje.setVisible(false);
            lblMensaje.setText("");
        });

        // Coloca el foco en el panel principal
        // evitando que un TextField tenga foco inicial
        Platform.runLater(() -> {
            loginRoot.requestFocus();
        });
    }

    /**
     * Método ejecutado al presionar el botón Login.
     * 
     * Proceso:
     * 1. Obtiene usuario y contraseña.
     * 2. Valida que los campos no estén vacíos.
     * 3. Autentica al usuario usando la clase Banco.
     * 4. Si las credenciales son correctas,
     *    abre la ventana principal.
     * 5. Si son incorrectas, muestra un mensaje de error.
     */
    @FXML
    private void onLoginButtonClick() {

        // Obtiene los datos ingresados eliminando espacios
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText().trim();

        // Valida que el usuario no esté vacío
        if (usuario.isEmpty()) {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Ingresa el usuario");
            return;
        }

        // Valida que la contraseña no esté vacía
        if (password.isEmpty()) {
            lblMensaje.setVisible(true);
            lblMensaje.setText("Ingresa la contraseña");
            return;
        }

        // Intenta autenticar al usuario
        Cuenta cuenta = Banco.autenticar(usuario, password);

        // Si la cuenta existe, abre la ventana principal
        if (cuenta != null) {
            abrirVentanaPrincipal();
        } else {

            // Mensaje si las credenciales son incorrectas
            lblMensaje.setVisible(true);
            lblMensaje.setText("Nombre de Usuario o Contraseña Incorrectos");
        }
    }

    /**
     * Abre la ventana principal del sistema.
     * 
     * Cambia la vista actual por "principal-view"
     * y maximiza la aplicación.
     */
    private void abrirVentanaPrincipal() {

        try {

            // Cambia la vista al panel principal
            App.setRoot("principal-view");

            // Maximiza la ventana principal
            App.maximizar();

        } catch (IOException e) {

            // Muestra errores en consola
            e.printStackTrace();
        }
    }
}