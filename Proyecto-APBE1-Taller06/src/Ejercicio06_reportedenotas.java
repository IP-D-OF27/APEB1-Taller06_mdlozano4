import java.util.Scanner;

/**
 * Ejercicio 06: Reporte de notas.
 * Generar un programa Java que permita ingresar 4 estudiantes;
 * por cada uno de ellos ingresar el nombre del estudiante
 * y el promedio de ciclo.
 * Presentar un reporte con el nombre, promedio y estado.
 * Se reprueba cuando la nota es menor a 7 puntos.
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio06_reportedenotas {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String reporte = "";
        String estado;

        for (int i = 1; i <= 4; i++) {
            System.out.print("Nombre del estudiante: ");
            String nombre = tcl.nextLine();

            System.out.print("Promedio: ");
            double promedio = tcl.nextDouble();
            tcl.nextLine();

            if (promedio >= 7) {
                estado = "Aprobado";
            } else {
                estado = "Reprobado";
            }

            reporte = reporte + nombre + "\t"
                    + promedio + "\t" + estado + "\n";
        }

        System.out.println("NOMBRE\tPROMEDIO\tESTADO");
        System.out.print(reporte);
    }
}
