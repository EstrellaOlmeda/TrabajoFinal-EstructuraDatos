package Actividad1;

import java.util.ArrayDeque;
import java.util.Deque;

public class Conversor {

    // Determinar la prioridad de los operadores
    public static int prioridad(char operador) {
        switch (operador) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            default:
                return 0; // '(' u otro caracter
        }
    }

    // Identificar si un caracter es operador
    public static boolean esOperador(char caracter) {
        return caracter == '+' || caracter == '-' || caracter == '*' || caracter == '/';
    }

    // Convertir expresion infija a postfija
    public static String infijaAPostfija(String expresion) {
        Deque<Character> pila = new ArrayDeque<>(); // pila de operadores
        StringBuilder salida = new StringBuilder();

        for (char c : expresion.toCharArray()) {
            if (c == ' ') {
                continue;
            }

            if (Character.isDigit(c)) {
                // Operando: pasa directo a la salida
                salida.append(c).append(' ');
            } else if (c == '(') {
                pila.push(c);
            } else if (c == ')') {
                // Sacar operadores hasta encontrar '('
                while (!pila.isEmpty() && pila.peek() != '(') {
                    salida.append(pila.pop()).append(' ');
                }
                if (pila.isEmpty()) {
                    throw new IllegalArgumentException("Parentesis desbalanceados");
                }
                pila.pop(); // descartar '('
            } else if (esOperador(c)) {
                // Asociatividad izquierda: se saca mientras la prioridad del tope sea >=
                while (!pila.isEmpty() && esOperador(pila.peek())
                        && prioridad(pila.peek()) >= prioridad(c)) {
                    salida.append(pila.pop()).append(' ');
                }
                pila.push(c);
            } else {
                throw new IllegalArgumentException("Caracter invalido: " + c);
            }
        }

        // Vaciar la pila
        while (!pila.isEmpty()) {
            char op = pila.pop();
            if (op == '(') {
                throw new IllegalArgumentException("Parentesis desbalanceados");
            }
            salida.append(op).append(' ');
        }

        return salida.toString().trim();
    }
}
