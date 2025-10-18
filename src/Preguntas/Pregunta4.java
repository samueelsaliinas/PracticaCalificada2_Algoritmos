package Preguntas;


import java.math.BigInteger;

public class Pregunta4 {

    public static void main(String[] args) {
        int n = 2025;
        System.out.println("Calculando la suma de los " + n + " primeros números de Fibonacci...");

        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;
        BigInteger suma = BigInteger.ONE;

        for (int i = 2; i < n; i++) {
            BigInteger c = a.add(b);
            suma = suma.add(c);
            a = b;
            b = c;
        }

        System.out.println("La suma de los " + n + " primeros números de Fibonacci es:");
        System.out.println(suma);
    }
}
