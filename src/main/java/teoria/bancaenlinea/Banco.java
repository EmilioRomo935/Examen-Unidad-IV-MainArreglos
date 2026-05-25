package teoria.bancaenlinea;

/**
 * Clase encargada de administrar las cuentas bancarias
 * del sistema de banca en línea.
 * 
 * Funciones principales:
 * - Almacenar las cuentas registradas.
 * - Autenticar usuarios.
 * - Mantener la sesión activa.
 * - Cerrar sesión.
 * - Proporcionar acceso a las cuentas.
 * 
 * Esta clase utiliza atributos y métodos estáticos,
 * por lo que no es necesario crear objetos de Banco.
 * 
 * @author Leonardo, Emilio y Xavi
 */
public class Banco {

    // =========================
    // ATRIBUTOS
    // =========================

    /**
     * Arreglo que almacena todas las cuentas
     * registradas en el sistema.
     */
    private static Cuenta[] cuentas = new Cuenta[3];

    /**
     * Cuenta actualmente autenticada.
     */
    private static Cuenta cuentaActual;

    // =========================
    // BLOQUE STATIC
    // =========================

    /**
     * Bloque de inicialización estática.
     * 
     * Se ejecuta automáticamente al iniciar la clase
     * y crea las cuentas predefinidas del sistema.
     */
    static {

        // Cuenta 1
        cuentas[0] = new Cuenta(
                "Juan Pérez",
                "123456789",
                "4491112233",
                "juan@correo.com",
                "juan",
                "1234",
                5000,
                "juan.png"
        );

        // Cuenta 2
        cuentas[1] = new Cuenta(
                "María López",
                "987654321",
                "4492223344",
                "maria@correo.com",
                "maria",
                "1234",
                8200,
                "maria.png"
        );

        // Cuenta 3
        cuentas[2] = new Cuenta(
                "Carlos García",
                "456789123",
                "4493334455",
                "carlos@correo.com",
                "carlos",
                "1234",
                12000,
                "carlos.png"
        );
    }

    // =========================
    // AUTENTICAR
    // =========================

    /**
     * Verifica si las credenciales ingresadas
     * pertenecen a alguna cuenta registrada.
     * 
     * Si la autenticación es correcta:
     * - Guarda la cuenta como sesión activa.
     * - Retorna la cuenta autenticada.
     * 
     * @param usuario Usuario ingresado.
     * @param password Contraseña ingresada.
     * @return Cuenta autenticada si existe,
     *         null en caso contrario.
     */
    public static Cuenta autenticar(
            String usuario,
            String password
    ) {

        // Recorrer todas las cuentas registradas
        for (int i = 0; i < cuentas.length; i++) {

            // Validar usuario y contraseña
            if (cuentas[i].validarCuenta(usuario, password)) {

                // Guardar sesión actual
                cuentaActual = cuentas[i];

                return cuentaActual;
            }
        }

        // Retornar null si no existe coincidencia
        return null;
    }

    // =========================
    // OBTENER CUENTA ACTUAL
    // =========================

    /**
     * Obtiene la cuenta actualmente autenticada.
     * 
     * @return Cuenta activa del sistema.
     */
    public static Cuenta getCuentaActual() {

        return cuentaActual;
    }

    // =========================
    // CERRAR SESIÓN
    // =========================

    /**
     * Finaliza la sesión actual del usuario.
     * 
     * La cuenta activa se establece en null.
     */
    public static void cerrarSesion() {

        cuentaActual = null;
    }

    // =========================
    // OBTENER CUENTAS
    // =========================

    /**
     * Obtiene todas las cuentas registradas
     * en el sistema.
     * 
     * @return Arreglo de cuentas.
     */
    public static Cuenta[] getCuentas() {

        return cuentas;
    }
}