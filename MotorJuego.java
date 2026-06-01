import java.util.ArrayList;
import java.util.List;

/**
 * Clase central que controla el estado del juego, el Game Loop y las entidades.
 */
public class MotorJuego {
    
    // Enum anidado: Evita Magic Strings y no gasta el límite de 6 clases físicas
    public enum Estado {
        MENU, JUGANDO, PAUSA, GAME_OVER
    }

    private Estado estadoActual;
    private List<EntidadVideojuego> entidades;
    private Jugador jugadorActual;

    // Constante para no usar Magic Numbers en el daño
    private static final int DANIO_POR_COLISION = 20;

    public MotorJuego() {
        this.estadoActual = Estado.MENU;
        this.entidades = new ArrayList<>();
    }

    public void iniciarPartida(Jugador jugador) {
        if (this.estadoActual == Estado.JUGANDO) {
            System.out.println("[ALERTA] Ya hay una partida en curso.");
            return;
        }
        this.estadoActual = Estado.JUGANDO;
        this.entidades.clear(); // Limpiamos entidades de partidas anteriores
        this.jugadorActual = jugador;
        this.entidades.add(jugador);
        System.out.println("[SISTEMA] Partida Iniciada. Estado: " + estadoActual);
    }

    public void pausarPartida() {
        if (this.estadoActual == Estado.JUGANDO) {
            this.estadoActual = Estado.PAUSA;
            System.out.println("[SISTEMA] Juego Pausado.");
        } else if (this.estadoActual == Estado.PAUSA) {
            this.estadoActual = Estado.JUGANDO;
            System.out.println("[SISTEMA] Juego Reanudado.");
        }
    }

    public void forzarGameOver() {
        this.estadoActual = Estado.GAME_OVER;
        System.out.println("[SISTEMA] GAME OVER. La nave ha sido destruida.");
    }

    public void agregarEntidad(EntidadVideojuego e) {
        this.entidades.add(e);
        System.out.println("[SISTEMA] Entidad añadida: " + e.getNombre());
    }

    /**
     * Simulación del Game Loop (Bucle de juego)
     */
    public void actualizar() {
        if (estadoActual != Estado.JUGANDO) {
            return; 
        }

        System.out.println("\n--- Frame de Actualización ---");
        for (EntidadVideojuego e : entidades) {
            e.actualizar();
            
            // Si la entidad es un enemigo, evaluamos su IA avanzada
            if (e instanceof Enemigo) {
                ((Enemigo) e).evaluarComportamiento(jugadorActual);
            }
        }
        verificarColisiones();
    }

    /**
     * Verifica si el jugador ha chocado contra algún enemigo u obstáculo.
     */
    private void verificarColisiones() {
        for (EntidadVideojuego e : entidades) {
            // Si la entidad no es el propio jugador, y sus coordenadas se superponen
            if (e != jugadorActual && jugadorActual.colisionaCon(e)) {
                System.out.println("[IMPACTO CRÍTICO] El jugador ha chocado con " + e.getNombre());
                jugadorActual.recibirDanio(DANIO_POR_COLISION);
                System.out.println("[INFO] Energía restante: " + jugadorActual.getEnergia());
                
                if (!jugadorActual.estaVivo()) {
                    forzarGameOver();
                }
            }
        }
    }

    public Estado getEstadoActual() { return estadoActual; }
    public Jugador getJugadorActual() { return jugadorActual; }
}