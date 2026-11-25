package Actividad1;

import java.util.ArrayDeque;
import java.util.Deque;

public class Evaluador {

    // Evaluar una expresion postfija
    public static double evaluarPostfija(String expresion) {
        Deque<Double> pila = new ArrayDeque<>(); // pila de operandos

        for (char c : expresion.toCharArray()) {
            if (c == ' ') {
                continue;
            }

            if (Character.isDigit(c)) {
                pila.push((double) (c - '0'));
            } else if (Conversor.esOperador(c)) {
                if (pila.size() < 2) {
                    throw new IllegalArgumentException("Expresion invalida");
                }
                double b = pila.pop(); // segundo operando
                double a = pila.pop(); // primer operando

                switch (c) {
                    case '+':
                        pila.push(a + b);
                        break;
                    case '-':
                        pila.push(a - b);
                        break;
                    case '*':
                        pila.push(a * b);
                        break;
                    case '/':
                        if (b == 0) {
                            throw new ArithmeticException("Division entre cero");
                        }
                        pila.push(a / b);
                        break;
                }
            } else {
                throw new IllegalArgumentException("Caracter invalido: " + c);
            }
        }

        if (pila.size() != 1) {
            throw new IllegalArgumentException("Expresion invalida");
        }
        return pila.pop();
    }
}