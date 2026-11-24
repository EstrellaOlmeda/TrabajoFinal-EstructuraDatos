package Actividad2;

import java.util.Scanner;

public class MainBancario {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Crear el simulador bancario
        SimuladorBancario simulador = new SimuladorBancario();

        int opcion;

        do {

            System.out.println("\n==================================");
            System.out.println("     SIMULADOR DE OPERACIONES");
            System.out.println("             BANCARIAS");
            System.out.println("==================================");
            System.out.println("1. Registrar deposito");
            System.out.println("2. Registrar retiro");
            System.out.println("3. Procesar siguiente operacion");
            System.out.println("4. Consultar operaciones pendientes");
            System.out.println("5. Mostrar historial completo");
            System.out.println("6. Consultar saldo disponible");
            System.out.println("7. Deshacer ultima operacion");
            System.out.println("8. Salir");
            System.out.println("==================================");

            System.out.print("Seleccione una opcion: ");

            try {

                opcion = Integer.parseInt(entrada.nextLine());

                switch (opcion) {

                    case 1:

                        System.out.print("Ingrese el monto del deposito: $");

                        double deposito = Double.parseDouble(entrada.nextLine());

                        if (deposito <= 0) {
                            System.out.println("El monto debe ser mayor que cero.");
                            break;
                        }

                        simulador.registrarOperacion("Deposito", deposito);

                        break;

                    case 2:

                        System.out.print("Ingrese el monto del retiro: $");

                        double retiro = Double.parseDouble(entrada.nextLine());

                        if (retiro <= 0) {
                            System.out.println("El monto debe ser mayor que cero.");
                            break;
                        }

                        simulador.registrarOperacion("Retiro", retiro);

                        break;

                    case 3:

                        simulador.procesarSiguiente();

                        break;

                    case 4:

                        simulador.mostrarPendientes();

                        break;

                    case 5:

                        simulador.mostrarHistorial();

                        break;

                    case 6:

                        System.out.println("\nSaldo disponible: $"
                                + simulador.consultarSaldo());

                        break;

                    case 7:

                        simulador.deshacerUltima();

                        break;

                    case 8:

                        System.out.println("\nGracias por utilizar el simulador.");

                        break;

                    default:

                        System.out.println("\nOpcion no valida.");

                }

            } catch (NumberFormatException e) {

                System.out.println("\nError: introduzca un numero valido.");

                opcion = 0;

            }

        } while (opcion != 8);

        entrada.close();
    }
}
