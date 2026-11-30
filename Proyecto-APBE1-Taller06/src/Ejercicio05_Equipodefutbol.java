import java.util.Scanner;

/**
 * Ejercicio 05: Equipo de futbol.
 * Generar una solucion que permita ingresar jugadores de futbol;
 * por cada jugador se debe solicitar el nombre, posicion en el
 * campo de juego, edad y estatura.
 * El ciclo de ingreso de informacion debera terminar cuando
 * el usuario lo decida.
 * Imprimir el listado de jugadores, promedio de edades y
 * promedio de estaturas usando una cadena de acumulacion.
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio05_Equipodefutbol {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int continuar = 1;
        int contador = 0;
        double sumaEdad = 0;
        double sumaEstatura = 0;
        String reporte = "";

        while (continuar == 1) {
            System.out.print("Nombre del jugador: ");
            String nombre = tcl.nextLine();

            System.out.print("Posicion: ");
            String posicion = tcl.nextLine();

            System.out.print("Edad: ");
            int edad = tcl.nextInt();

            System.out.print("Estatura: ");
            double estatura = tcl.nextDouble();

            contador++;
            sumaEdad = sumaEdad + edad;
            sumaEstatura = sumaEstatura + estatura;

            reporte = reporte + contador + ". " + nombre
                    + " -" + posicion + "-, edad " + edad
                    + ", estatura " + estatura + "\n";

            System.out.print("Otro jugador? (1=si, 0=no): ");
            continuar = tcl.nextInt();
            tcl.nextLine();
        }
        
        System.out.println("Listado de Jugadores");
        System.out.print(reporte);
        System.out.println("Promedio de edades: " + sumaEdad / contador);
        System.out.println("Promedio de estaturas: " + sumaEstatura / contador);
    }
}