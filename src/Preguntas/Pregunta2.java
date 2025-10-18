
package Preguntas;

import java.util.LinkedList;
import java.util.Queue;

public class Pregunta2 {

    // Método que compara dos colas del mismo tipo
    public static <T> boolean sonColasIdenticas(Queue<T> cola1, Queue<T> cola2) {
        // Si tienen tamaños distintos, no pueden ser iguales
        if (cola1.size() != cola2.size()) {
            return false;
        }

        // Copias para no modificar las colas originales
        Queue<T> copia1 = new LinkedList<>(cola1);
        Queue<T> copia2 = new LinkedList<>(cola2);

        // Comparar elemento por elemento
        while (!copia1.isEmpty()) {
            T elemento1 = copia1.poll();
            T elemento2 = copia2.poll();

            if (!elemento1.equals(elemento2)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Crear dos colas
        Queue<Integer> cola1 = new LinkedList<>();
        Queue<Integer> cola2 = new LinkedList<>();

        // Agregar elementos
        cola1.add(10);
        cola1.add(20);
        cola1.add(30);

        cola2.add(10);
        cola2.add(20);
        cola2.add(30);

        // Comparar colas
        boolean resultado = sonColasIdenticas(cola1, cola2);

        // Mostrar resultado
        if (resultado) {
            System.out.println("Las colas son idénticas.");
        } else {
            System.out.println("Las colas son diferentes.");
        }
    }
}

