package Actividad1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   EVALUADOR DE EXPRESIONES");
        System.out.println("================================");

        System.out.print("Introduce una expresion infija: ");

        String expresion = entrada.nextLine();

        try {

            // Convertir de infija a postfija
            String postfija =
                    Conversor.infijaAPostfija(expresion);

            // Evaluar la expresion postfija
            double resultado =
                    Evaluador.evaluarPostfija(postfija);

            // Mostrar los resultados
            System.out.println("\nExpresion postfija: " + postfija);

            // Mostrar enteros sin decimales innecesarios
            if (resultado == Math.rint(resultado)) {
                System.out.println("Resultado: " + (long) resultado);
            } else {
                System.out.println("Resultado: " + resultado);
            }

        } catch (ArithmeticException | IllegalArgumentException e) {

            System.out.println("\nERROR: " + e.getMessage());

        }

        entrada.close();
    }
}