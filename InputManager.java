/**
 * Clase encargada de procesar los comandos simulados del usuario.
 */
public class InputManager {
    private MotorJuego motor;

    // Constantes de comandos para evitar Magic Strings
    public static final String CMD_ARRIBA = "ARRIBA";
    public static final String CMD_ABAJO = "ABAJO";
    public static final String CMD_IZQUIERDA = "IZQUIERDA";
    public static final String CMD_DERECHA = "DERECHA";
    public static final String CMD_ACCION = "ACCION";
    public static final String CMD_PAUSA = "PAUSA";

    public InputManager(MotorJuego motor) {
        this.motor = motor;
    }

    /**
     * Imita una pulsación de botón táctil o tecla
     */
    public void procesarComando(String comando) {
        System.out.println(">> Input recibido: [" + comando + "]");

        // La pausa se puede activar en cualquier momento
        if (comando.equals(CMD_PAUSA)) {
            motor.pausarPartida();
            return;
        }

        // Si el juego no está activo, no procesamos movimiento
        if (motor.getEstadoActual() != MotorJuego.Estado.JUGANDO) {
            System.out.println("[SISTEMA] Ignorando comando. El juego no está en curso.");
            return;
        }

        Jugador jugador = motor.getJugadorActual();
        if (jugador == null) return;

        // Procesamiento del movimiento usando la cuadrícula (x, y)
        switch (comando) {
            case CMD_ARRIBA: 
                jugador.mover(0, 1); 
                break;
            case CMD_ABAJO: 
                jugador.mover(0, -1); 
                break;
            case CMD_DERECHA: 
                jugador.mover(1, 0); 
                break;
            case CMD_IZQUIERDA: 
                jugador.mover(-1, 0); 
                break;
            case CMD_ACCION: 
                System.out.println("[ACCIÓN] " + jugador.getNombre() + " dispara sus láseres de plasma!"); 
                break;
            default: 
                System.out.println("[ERROR] Comando desconocido.");
        }
    }
}
