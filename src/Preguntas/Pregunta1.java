
package Preguntas;
import java.util.LinkedList;
import java.util.Queue;

public class Pregunta1 {
    static final int NUM_CARROS = 25;
    static final int NUM_CAJAS = 3;
    static final int TOTAL_CLIENTES = 50; // Número total de clientes para la simulación

    static Queue<String> carritosDisponibles = new LinkedList<>();
    static Queue<Cliente> clientesEsperandoCarrito = new LinkedList<>();
    static Queue<Cliente>[] cajas = new LinkedList[NUM_CAJAS];

    public static void main(String[] args) {
        // Inicializar carritos disponibles
        for (int i = 1; i <= NUM_CARROS; i++) {
            carritosDisponibles.add("Carrito-" + i);
        }

        // Inicializar colas para cajas
        for (int i = 0; i < NUM_CAJAS; i++) {
            cajas[i] = new LinkedList<>();
        }

        // Simulación llegada de clientes
        for (int i = 1; i <= TOTAL_CLIENTES; i++) {
            Cliente cliente = new Cliente("Cliente-" + i);

            if (carritosDisponibles.isEmpty()) {
                System.out.println(cliente.nombre + " espera por un carrito disponible.");
                clientesEsperandoCarrito.add(cliente);
            } else {
                asignarCarritoYComprar(cliente);
            }

            procesarPagos();
        }

        // Procesar los clientes que quedan en las cajas
        while (hayClientesEnCajas()) {
            procesarPagos();
        }

        System.out.println("Simulación finalizada.");
    }

    // Asigna carrito, simula compra y pone al cliente en la cola más corta de caja
    private static void asignarCarritoYComprar(Cliente cliente) {
        cliente.carrito = carritosDisponibles.poll();
        System.out.println(cliente.nombre + " recibe " + cliente.carrito + " y realiza su compra.");

        // Simulación compra (puede ser tiempo o simple pausa)
        try {
            Thread.sleep(50); // tiempo simulado de compra
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Colocar al cliente en la caja con menor cola
        int cajaMasCorta = cajaConMenosClientes();
        cajas[cajaMasCorta].add(cliente);
        System.out.println(cliente.nombre + " se coloca en la caja " + (cajaMasCorta + 1) +
                " (cola tamaño: " + cajas[cajaMasCorta].size() + ")");
    }

    // Procesa el pago de un cliente en cada caja (si hay)
    private static void procesarPagos() {
        for (int i = 0; i < NUM_CAJAS; i++) {
            if (!cajas[i].isEmpty()) {
                Cliente clientePagando = cajas[i].poll();
                System.out.println(clientePagando.nombre + " paga en caja " + (i + 1) +
                        " y libera " + clientePagando.carrito);
                carritosDisponibles.add(clientePagando.carrito);

                // Si hay clientes esperando carrito, asignar carrito liberado y empezar compra
                if (!clientesEsperandoCarrito.isEmpty()) {
                    Cliente siguienteCliente = clientesEsperandoCarrito.poll();
                    asignarCarritoYComprar(siguienteCliente);
                }
            }
        }
    }

    // Devuelve índice de caja con menos clientes en cola
    private static int cajaConMenosClientes() {
        int min = Integer.MAX_VALUE;
        int index = 0;
        for (int i = 0; i < NUM_CAJAS; i++) {
            if (cajas[i].size() < min) {
                min = cajas[i].size();
                index = i;
            }
        }
        return index;
    }

    // Verifica si aún quedan clientes en alguna caja
    private static boolean hayClientesEnCajas() {
        for (Queue<Cliente> caja : cajas) {
            if (!caja.isEmpty()) return true;
        }
        return false;
    }

    // Clase cliente con nombre y carrito asignado
    static class Cliente {
        String nombre;
        String carrito;

        Cliente(String nombre) {
            this.nombre = nombre;
            this.carrito = null;
        }
    }
}
