package examen recuperatorio;

import java.util.ArrayList;
import java.util.Scanner;
void main() {
    private static ArrayList<viajes> flota = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main (String[]args){

        int opcion = 0;
        do {
            System.out.println("\n=== MENU  ===");
            System.out.println("1: Registrar un nuevo viaje");
            System.out.println("2: Mostrar todos los viajes realizados");
            System.out.println("3: Ordenar los viajes por costo");
            System.out.println("4: Ordenar los viajes por nombre de pasajero");
            System.out.println("5: Mostrar el total recaudado");
            System.out.print("Seleccione una opcion: ");

            String input = scanner.nextLine();
            try {
                opcion = Integer.parseInt(input);
                procesarOpcion(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Opcion invalida. Ingrese un número.");
            }
        } while (opcion != 6);
    }

    private static void procesarOpcion ( int opcion){
        switch (opcion) {
            case 1:
                RegistrarNuevoViaje();
                break;
            case 2:
                MostrarTodosLosviajes();
                break;
            case 3:

                break;
            case 4:

                break;
            case 5:

                break;
            case 6:
                System.out.println("Saliendo del sistema...");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

}
    private void MostrarTodosLosviajes() {
        ArrayList<viajes> copia = new ArrayList<>(flota);
        int n = copia.size();
        System.out.println("los viajes son:");
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                System.out.println(copia(j));
            }
        }
    }


    private void RegistrarNuevoViaje() {
        System.out.println("Que tipo de veiculo:");
        String input = scanner.nextLine();
        veiculotipo = String.toString(input);
        if( veiculotipo equals "Colectivo") {
        }
        System.out.println("cual es la pantente:");
        String input2 = scanner.nextLine();
        patente = String.toString(input2);
        System.out.println("cual es el presio:");



    }
    private void MostrarTotalRecaudado(){

    }

