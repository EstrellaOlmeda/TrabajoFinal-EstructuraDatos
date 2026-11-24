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

        // TODO: Crear la operacion y agregarla
        // a la cola de pendientes y al historial

    }


    // Procesar la siguiente operacion pendiente
    public void procesarSiguiente() {

        // TODO: Extraer la siguiente operacion
        // Comprobar si puede realizarse
        // Actualizar saldo y estado
        // Guardar en la pila si fue procesada correctamente

    }


    // Mostrar operaciones pendientes
    public void mostrarPendientes() {

        // TODO: Recorrer e imprimir la cola

    }


    // Mostrar historial completo
    public void mostrarHistorial() {

        // TODO: Recorrer e imprimir la lista

    }


    // Consultar saldo
    public double consultarSaldo() {

        // TODO: Devolver el saldo actual

        return saldo;
    }


    // Deshacer la ultima operacion procesada correctamente
    public void deshacerUltima() {

        // TODO: Extraer la ultima operacion de la pila
        // Revertir su efecto en el saldo
        // Cambiar su estado a deshecha

    }
}