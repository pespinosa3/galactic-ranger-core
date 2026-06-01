### PABLO ESPINOSA PÉREZ
### Examen Final Entornos de Desarrollo
# 🚀 Galactic Ranger Engine - Motor Core 2D

## 1. Título y Temática Elegida
El proyecto simula la lógica interna y el motor base para **"Galactic Ranger"**, un videojuego tipo shooter/arcade espacial en 2D basado en un sistema de cuadrícula. El objetivo del motor es gestionar entidades espaciales (naves y asteroides), procesar entradas simuladas de un usuario y calcular matemáticas de colisiones e inteligencia artificial de persecución.

## 2. Arquitectura del Software
Para respetar el límite estricto de máximo 6 clases y asegurar la máxima nota en calidad de código (ausencia de *Magic Numbers* y *Magic Strings*), la arquitectura se ha diseñado de la siguiente manera:

1. **EntidadVideojuego (Clase Abstracta):** Define los atributos encapsulados `protected` y la lógica base de colisiones por cajas (AABB).
2. **Jugador:** Hereda de la entidad base. Gestiona el movimiento del usuario y su puntuación, utilizando constantes para definir su energía y dimensiones iniciales.
3. **Enemigo:** Hereda de la entidad base. Incorpora un sistema de IA (*Funcionalidad Avanzada*) que calcula la distancia matemática hacia el jugador para transicionar del estado `PATRULLAR` a `PERSEGUIR`.
4. **MotorJuego:** El cerebro del sistema. Contiene un `Enum` interno (`Estado`) para controlar el flujo de la partida de forma segura, almacena la colección de entidades y ejecuta el *Game Loop* evaluando colisiones.
5. **InputManager:** Procesa los comandos del jugador utilizando constantes públicas estáticas para mapear las acciones (ej. `CMD_ARRIBA`), evitando evaluar strings crudos.
6. **Main:** Clase conductora que escenifica de forma secuencial una partida, imprimiendo los *logs* de la simulación por consola.

---

## 3. Diagramas UML (Mermaid)

### Diagrama de Clases UML
classDiagram
    direction TOP_BOTTOM
    
    class Estado {
        <<enumeration>>
        MENU
        JUGANDO
        PAUSA
        GAME_OVER
    }

    class MotorJuego {
        - Estado estadoActual
        - List~EntidadVideojuego~ entidades
        - Jugador jugadorActual
        - static final int DANIO_POR_COLISION
        + MotorJuego()
        + iniciarPartida(Jugador jugador) void
        + pausarPartida() void
        + forzarGameOver() void
        + agregarEntidad(EntidadVideojuego e) void
        + actualizar() void
        - verificarColisiones() void
        + getEstadoActual() Estado
        + getJugadorActual() Jugador
    }

    class InputManager {
        - MotorJuego motor
        + static final String CMD_ARRIBA
        + static final String CMD_PAUSA
        + InputManager(MotorJuego motor)
        + procesarComando(String comando) void
    }

    class EntidadVideojuego {
        <<abstract>>
        # int x
        # int y
        # int ancho
        # int alto
        # String nombre
        # int energia
        + EntidadVideojuego(int x, int y, int ancho, int alto, String nombre, int energia)
        + actualizar() void*
        + colisionaCon(EntidadVideojuego otra) boolean
        + recibirDanio(int cantidad) void
        + estaVivo() boolean
        + getters()
    }

    class Jugador {
        - int puntuacion
        - static final int ANCHO_JUGADOR
        - static final int ENERGIA_INICIAL
        + Jugador(int x, int y, String nombre)
        + actualizar() void
        + mover(int dx, int dy) void
        + ganarPuntos(int puntos) void
    }

    class Enemigo {
        - String estadoIA
        - static final int RANGO_VISION
        + static final String ESTADO_PATRULLA
        + Enemigo(int x, int y, String nombre)
        + actualizar() void
        + evaluarComportamiento(Jugador jugador) void
    }

    MotorJuego "1" *-- "many" EntidadVideojuego : contiene
    MotorJuego "1" *-- "1" InputManager : usa
    MotorJuego *-- Estado : contiene enum anidado
    EntidadVideojuego <|-- Jugador : hereda
    EntidadVideojuego <|-- Enemigo : hereda




### Diagrama de Casos de Uso

    flowchart LR
    %% Actor simulado con un nodo circular
    Jugador((Actor:\nJugador))

    %% Límite del sistema (System Boundary)
    subgraph Motor_Galactic_Ranger [Motor Galactic Ranger]
        direction TB
        CU01([CU-01: Iniciar Partida])
        CU02([CU-02: Procesar Entrada])
        CU03([CU-03: Pausar/Reanudar])
        CU04([CU-04: Simular Colisión e IA])
    end

    %% Relaciones del actor con los Casos de Uso
    Jugador --> CU01
    Jugador --> CU02
    Jugador --> CU03

    %% Relación Include entre casos de uso
    CU02 -. "<< include >>" .-> CU04



## 4. Especificación de Casos de Uso

### 📝 CU-01: Iniciar Partida
* **Objetivo:** Cambiar el estado del motor para arrancar el bucle del juego e inicializar las entidades base.
* **Actor Principal:** Jugador (a través de la consola).
* **Precondiciones:** El sistema debe estar en estado `MENU` o `GAME_OVER`.
* **Flujo Principal:** (1) El jugador introduce el comando de inicio. (2) El sistema cambia el `estadoActual` a `JUGANDO`. (3) El sistema limpia las entidades anteriores y vincula al `Jugador` y los `Enemigos`. (4) El sistema lanza el primer ciclo del bucle.
* **Flujos Alternativos:** Si el sistema ya está en estado `JUGANDO`, se deniega la acción lanzando un mensaje de advertencia.
* **Postcondiciones:** El juego pasa a estar activo (`JUGANDO`) y listo para recibir inputs de control.
* **Reglas de Negocio:** No se puede iniciar una nueva partida si ya existe una sesión en ejecución activa.

---

### 📝 CU-02: Procesar Entrada y Detectar Colisión
* **Objetivo:** Desplazar al jugador por la cuadrícula simulada, actualizar la IA del enemigo y comprobar impactos matemáticos.
* **Actor Principal:** Jugador.
* **Precondiciones:** El juego debe estar estrictamente en estado `JUGANDO`.
* **Flujo Principal:** (1) El jugador envía un comando de movimiento. (2) `InputManager` altera las coordenadas del `Jugador`. (3) El motor ejecuta `actualizar()`, recalculando la IA del enemigo según la nueva distancia. (4) El motor evalúa matemáticamente (AABB) si las cajas de colisión se superponen. (5) Se detecta colisión, restando energía al jugador.
* **Flujos Alternativos:** Si el juego está en `PAUSA`, el comando de movimiento es interceptado e ignorado por el sistema.
* **Postcondiciones:** Las coordenadas cambian, los estados de vida se actualizan y el log muestra las interacciones.
* **Reglas de Negocio:** La vida (energía) del jugador no puede descender por debajo de 0 (se controla y se lanza un forzarGameOver).

---

## 5. 🤖 Bitácora de Uso de Inteligencia Artificial

* **Herramienta y Rol:** Se utilizó *Gemini* asumiendo el rol de Ingeniero de Software Principal y Consultor de Arquitectura Java para asegurar el cumplimiento estricto de las reglas.
* **Muestra de Prompt 1 (Arquitectura):** "Actúa como un desarrollador experto en Java. Diseña la estructura de clases para un motor de videojuego 2D por consola limitándote a un máximo de 6 clases. Incluye herencia y un gestor de colisiones sin usar Magic Numbers."
* **Muestra de Prompt 2 (Funcionalidad Avanzada):** "Implementa ahora el comportamiento de la IA en la clase Enemigo. Necesito que calcule matemáticamente la distancia hacia el Jugador y si está dentro de su rango de visión, cambie su estado de PATRULLAR a PERSEGUIR modificando sus coordenadas."
* **Control de Errores de la IA:** Durante la fase inicial del diseño, la IA intentó delegar el cálculo de impactos en una clase separada. Esto suponía un error crítico de sobre-ingeniería que habría roto la limitación estricta de 6 clases impuesta en la rúbrica. Se le ordenó rectificar el diseño introduciendo la lógica matemática directamente dentro de la clase base abstracta `EntidadVideojuego` e integrando un validador en el bucle principal.
* **Reflexión Crítica:** Programar un motor asistido por IA bajo presión de tiempo es extremadamente útil para generar código repetitivo y modelar diagramas a gran velocidad. Sin embargo, el peligro principal es la *alucinación arquitectónica*: la IA tiende a sugerir patrones de diseño avanzados que, aunque correctos en un entorno empresarial, incumplen las restricciones académicas de un examen. Esto exige asumir un rol de revisor crítico constante en lugar de ser un simple copista.
