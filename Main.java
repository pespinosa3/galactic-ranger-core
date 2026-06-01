/**
 * Clase conductora para simular el funcionamiento del motor por consola.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO GALACTIC RANGER ENGINE ===\n");

        // 1. Inicializamos el cerebro y el gestor de controles
        MotorJuego motor = new MotorJuego();
        InputManager input = new InputManager(motor);

        // 2. Creamos nuestras entidades
        Jugador jugador = new Jugador(0, 0, "Nave Alpha");
        Enemigo asteroide = new Enemigo(1, 1, "Asteroide Gigante"); // Está en x=1, y=1

        // 3. Iniciamos la partida
        motor.iniciarPartida(jugador);
        motor.agregarEntidad(asteroide);

        // 4. Simulamos el primer ciclo del juego
        motor.actualizar();

        // 5. Simulamos comandos del usuario
        System.out.println("\n[SIMULACIÓN] El jugador intenta acercarse al asteroide...");
        input.procesarComando(InputManager.CMD_ARRIBA);   // y = 1
        input.procesarComando(InputManager.CMD_DERECHA);  // x = 1 -> ¡Mismas coordenadas que el asteroide!
        input.procesarComando(InputManager.CMD_ACCION);   // Dispara

        // 6. Simulamos el segundo ciclo del juego (Aquí debe saltar la colisión)
        motor.actualizar();

        // 7. Probamos el sistema de pausa
        System.out.println("\n[SIMULACIÓN] El jugador pausa el juego...");
        input.procesarComando(InputManager.CMD_PAUSA);
        
        // Si intentamos movernos en pausa, el InputManager debe ignorarlo
        input.procesarComando(InputManager.CMD_ABAJO);
        motor.actualizar();
        
        System.out.println("\n=== SIMULACIÓN FINALIZADA ===");
    }
}