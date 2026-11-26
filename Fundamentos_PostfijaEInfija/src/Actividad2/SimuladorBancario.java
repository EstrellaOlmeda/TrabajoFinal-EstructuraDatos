package Actividad2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class SimuladorBancario {

    // Saldo inicial de la cuenta
    private double saldo = 1000.0;

    // Identificador de las operaciones
    private int siguienteId = 1;

    // Cola de operaciones pendientes
    private Queue<Operacion> pendientes = new LinkedList<>();

    // Pila de operaciones procesadas correctamente
    private Stack<Operacion> procesadas = new Stack<>();

    // Lista del historial completo
    private List<Operacion> historial = new ArrayList<>();


    // Registrar una nueva operacion
    public void registrarOperacion(String tipo, double monto) {

        // a la cola de pendientes y al historial

        if (!Double.isFinite(monto) || monto <= 0) {
            System.out.println("Monto no valido.");
            return;
        }

        Operacion operacion = new Operacion(siguienteId, tipo, monto, "Pendiente");

        siguienteId++;

        pendientes.offer(operacion);
        historial.add(operacion);

        System.out.println("Operacion registrada correctamente.");
        System.out.println(operacion);


    }


    // Procesar la siguiente operacion pendiente
    public void procesarSiguiente() {
        // Comprobar si puede realizarse
        // Actualizar saldo y estado
        // Guardar en la pila si fue procesada correctamente

        if (pendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes.");
            return;
        }

        Operacion operacion = pendientes.poll();

        if (operacion.getTipo().equals("Deposito")) {

            saldo += operacion.getMonto();
            operacion.setEstado("Procesada");
            procesadas.push(operacion);

            System.out.println("Deposito realizado correctamente.");

        } else if (operacion.getTipo().equals("Retiro")) {

            if (saldo >= operacion.getMonto()) {

                saldo -= operacion.getMonto();
                operacion.setEstado("Procesada");
                procesadas.push(operacion);

                System.out.println("Retiro realizado correctamente.");

            } else {

                operacion.setEstado("Rechazada");

                System.out.println("Retiro rechazado: saldo insuficiente.");
            }

        } else {

            operacion.setEstado("Rechazada");

            System.out.println("Tipo de operacion no valido.");
        }

        System.out.println(operacion);
        System.out.println("Saldo actual: $" + saldo);



    }


    // Mostrar operaciones pendientes
    public void mostrarPendientes() {


        if (pendientes.isEmpty()) {
            System.out.println("No hay operaciones pendientes.");
            return;
        }

        System.out.println("\n--- OPERACIONES PENDIENTES ---");

        for (Operacion operacion : pendientes) {
            System.out.println(operacion);
        }

    }


    // Mostrar historial completo
    public void mostrarHistorial() {

        if (historial.isEmpty()) {
            System.out.println("El historial esta vacio.");
            return;
        }

        System.out.println("\n--- HISTORIAL COMPLETO ---");

        for (Operacion operacion : historial) {
            System.out.println(operacion);
        }


    }


    // Consultar saldo
    public double consultarSaldo() {

        return saldo;
    }


    // Deshacer la ultima operacion procesada correctamente
    public void deshacerUltima() {


        // Revertir su efecto en el saldo
        // Cambiar su estado a deshecha

        if (procesadas.isEmpty()) {
            System.out.println("No hay operaciones para deshacer.");
            return;
        }

        Operacion operacion = procesadas.pop();

        if (operacion.getTipo().equals("Deposito")) {

            saldo -= operacion.getMonto();

        } else if (operacion.getTipo().equals("Retiro")) {

            saldo += operacion.getMonto();
        }

        operacion.setEstado("Deshecha");

        System.out.println("Operacion deshecha correctamente.");
        System.out.println(operacion);
        System.out.println("Saldo actual: $" + saldo);
    }


}