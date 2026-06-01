/**
 * Clase conductora actualizada para demostrar la IA de persecución avanzada y colisiones.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO GALACTIC RANGER ENGINE (MODO IA AVANZADA) ===\n");

        MotorJuego motor = new MotorJuego();

        //esta linea ya no la necesito, es una pequeña correccion que le he hecho a la IA, ahora volveré a hacer el git add, commit y push del main
        //InputManager input = new InputManager(motor);

        // El jugador empieza en (0,0) y el enemigo en (3,3) 
        // Como la distancia es corta (3 casillas), entrará en su rango de visión (5 casillas)
        Jugador jugador = new Jugador(0, 0, "Nave Alpha");
        Enemigo cazaEnemigo = new Enemigo(3, 3, "Caza Kylo"); 

        motor.iniciarPartida(jugador);
        motor.agregarEntidad(cazaEnemigo);

        // Simulación del Game Loop paso a paso para ver avanzar la IA
        System.out.println("\n--- [TURNO 1] El juego arranca. El enemigo patrulla o detecta ---");
        motor.actualizar(); 

        System.out.println("\n--- [TURNO 2] El jugador se queda quieto. El enemigo debería avanzar hacia (2,2) ---");
        motor.actualizar();

        System.out.println("\n--- [TURNO 3] El enemigo avanza hacia (1,1) ---");
        motor.actualizar();

        System.out.println("\n--- [TURNO 4] El enemigo llega a (0,0) -> ¡DEBE SALTAR COLISIÓN E IMPACTO! ---");
        motor.actualizar();

        System.out.println("\n=== SIMULACIÓN DE IA AVANZADA FINALIZADA ===");
    }
}