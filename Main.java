import java.util.EmptyStackException;

// --- PARTE 1: Definir el TDA BitacoraStack ---
class BitacoraStack {
    private Nodo cima;
    private int tamano;

    // Clase interna para los nodos de la pila
    private class Nodo {
        String evento;
        Nodo siguiente;

        Nodo(String evento) {
            this.evento = evento;
        }
    }

    public BitacoraStack() {
        this.cima = null;
        this.tamano = 0;
    }

    // Método push
    public void registrar(String evento) {
        Nodo nuevoNodo = new Nodo(evento);
        nuevoNodo.siguiente = cima;
        cima = nuevoNodo;
        tamano++;
    }

    // Método top/peek
    public String consultarUltimo() {
        if (estaVacia()) {
            throw new EmptyStackException();
        }
        return cima.evento;
    }

    // Método pop
    public String eliminarUltimo() {
        if (estaVacia()) {
            throw new EmptyStackException();
        }
        String eventoRemovido = cima.evento;
        cima = cima.siguiente;
        tamano--;
        return eventoRemovido;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int totalEventos() {
        return tamano;
    }
}

// --- PARTE 2: La Misión: Sistema de Alerta ---
public class Main {
    public static void main(String[] args) {
        BitacoraStack bitacora = new BitacoraStack();

        System.out.println("=== INICIANDO SISTEMA DE BITÁCORA USS ALGORITMO ===\n");

        // 1. Registrar 6 eventos
        bitacora.registrar("Motor de estribor encendido");
        bitacora.registrar("Velocidad warp alcanzada");
        bitacora.registrar("Señal de comunicación estable");
        bitacora.registrar("Anomalía detectada en sector 7");
        bitacora.registrar("Escudos al 40%");
        bitacora.registrar("ERROR CRÍTICO: fallo en sistema de navegación");

        // 2. Consultar e imprimir el último
        try {
            String ultimo = bitacora.consultarUltimo();
            System.out.println("Último evento registrado: " + ultimo);

            // 3. Protocolo de revisión por ERROR
            if (ultimo.contains("ERROR")) {
                System.out.println("\n[!] ALERTA DETECTADA: Ejecutando protocolo de revisión...");
                System.out.println("Deshaciendo los últimos 3 registros para análisis:");
                
                for (int i = 1; i <= 3; i++) {
                    if (!bitacora.estaVacia()) {
                        System.out.println("Removiendo: " + bitacora.eliminarUltimo());
                    }
                }
            }
        } catch (EmptyStackException e) {
            System.out.println("Error: El sistema de bitácora está vacío.");
        }

        // 4. Estado actual
        System.out.println("\n=== ESTADO ACTUAL DE LA BITÁCORA ===");
        System.out.println("Total de eventos restantes: " + bitacora.totalEventos());
        if (!bitacora.estaVacia()) {
            System.out.println("Evento actual en la cima: " + bitacora.consultarUltimo());
        } else {
            System.out.println("La bitácora quedó vacía tras el protocolo.");
        }
    }
}

/* --- PARTE 3: Pregunta de Reflexión ---
La Pila es ideal porque respeta el principio LIFO (Last-In, First-Out), permitiendo acceso inmediato al evento 
más reciente en una emergencia. Si se usara una lista normal por índice, el acceso al último elemento 
sería menos eficiente (O(n) si no se conoce el tamaño) y permitiría modificar registros antiguos, 
rompiendo la integridad cronológica del sistema de seguridad de la nave.
*/