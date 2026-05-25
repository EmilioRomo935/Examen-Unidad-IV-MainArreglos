package teoria.bancaenlinea;

/**
 * Clase que representa una cuenta bancaria dentro
 * del sistema de banca en línea.
 * 
 * Esta clase almacena la información del cliente:
 * - Datos personales.
 * - Credenciales de acceso.
 * - Saldo disponible.
 * - Fotografía del usuario.
 * 
 * Además permite realizar operaciones bancarias
 * como depósitos y retiros.
 * 
 * @author Leonardo, Emilio y Xavi
 */
public class Cuenta {

    // =========================
    // ATRIBUTOS
    // =========================

    /**
     * Nombre completo del titular.
     */
    private String nombre;

    /**
     * Número de cuenta bancaria.
     */
    private String numeroCuenta;

    /**
     * Número telefónico del cliente.
     */
    private String telefono;

    /**
     * Correo electrónico del cliente.
     */
    private String email;

    /**
     * Nombre de usuario para iniciar sesión.
     */
    private String login;

    /**
     * Contraseña del usuario.
     */
    private String password;

    /**
     * Saldo actual disponible en la cuenta.
     */
    private double saldo;

    /**
     * Ruta de la fotografía del usuario.
     */
    private String foto;

    // =========================
    // CONSTRUCTOR
    // =========================

    /**
     * Constructor de la clase Cuenta.
     * 
     * Inicializa todos los datos de la cuenta bancaria.
     * 
     * @param nombre Nombre completo del usuario.
     * @param numeroCuenta Número de cuenta bancaria.
     * @param telefono Número telefónico.
     * @param email Correo electrónico.
     * @param login Usuario para iniciar sesión.
     * @param password Contraseña del usuario.
     * @param saldo Saldo inicial de la cuenta.
     * @param foto Ruta de la fotografía del usuario.
     */
    public Cuenta(
            String nombre,
            String numeroCuenta,
            String telefono,
            String email,
            String login,
            String password,
            double saldo,
            String foto
    ) {

        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.telefono = telefono;
        this.email = email;
        this.login = login;
        this.password = password;
        this.saldo = saldo;
        this.foto = foto;
    }

    // =========================
    // VALIDAR CUENTA
    // =========================

    /**
     * Verifica si las credenciales ingresadas
     * coinciden con las almacenadas en la cuenta.
     * 
     * @param usuario Usuario ingresado.
     * @param clave Contraseña ingresada.
     * @return true si las credenciales son correctas,
     *         false en caso contrario.
     */
    public boolean validarCuenta(String usuario, String clave) {

        return login.equals(usuario)
                && password.equals(clave);
    }

    // =========================
    // DEPOSITAR
    // =========================

    /**
     * Realiza un depósito a la cuenta.
     * 
     * Validaciones:
     * - La cantidad debe ser mayor a cero.
     * 
     * @param cantidad Dinero a depositar.
     * @return true si el depósito fue exitoso,
     *         false si la cantidad es inválida.
     */
    public boolean depositar(double cantidad) {

        // Validar cantidad positiva
        if (cantidad <= 0) {
            return false;
        }

        // Aumentar saldo
        saldo += cantidad;

        return true;
    }

    // =========================
    // RETIRAR
    // =========================

    /**
     * Realiza un retiro de la cuenta.
     * 
     * Validaciones:
     * - La cantidad debe ser mayor a cero.
     * - No se puede retirar más dinero del disponible.
     * 
     * @param cantidad Dinero a retirar.
     * @return true si el retiro fue exitoso,
     *         false si no hay saldo suficiente
     *         o la cantidad es inválida.
     */
    public boolean retirar(double cantidad) {

        // Validar cantidad y saldo disponible
        if (cantidad <= 0 || cantidad > saldo) {
            return false;
        }

        // Restar saldo
        saldo -= cantidad;

        return true;
    }

    // =========================
    // GETTERS
    // =========================

    /**
     * Obtiene el nombre del usuario.
     * 
     * @return Nombre completo.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el número de cuenta.
     * 
     * @return Número de cuenta.
     */
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * Obtiene el número telefónico.
     * 
     * @return Teléfono del usuario.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene el correo electrónico.
     * 
     * @return Correo del usuario.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Obtiene el usuario de inicio de sesión.
     * 
     * @return Usuario login.
     */
    public String getLogin() {
        return login;
    }

    /**
     * Obtiene la contraseña del usuario.
     * 
     * @return Contraseña almacenada.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Obtiene el saldo actual.
     * 
     * @return Saldo disponible.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Obtiene la ruta de la fotografía.
     * 
     * @return Ruta de la imagen.
     */
    public String getFoto() {
        return foto;
    }
}