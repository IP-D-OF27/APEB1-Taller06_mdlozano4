import java.util.Scanner;

/**
 Ejercicio 04: Realizar un programa Java que permita pedir por teclado el 
 nombre de 5 empleados Por cada empleado se debe solicitar el nombre, 
 numero de días trabajados y costo del día trabajo Calcular el valor a 
 cancelar por la empresa para cada empleado Presentar un reporte como el 
 siguiente:

NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10			   $2.5			$25
Nombre 2	11			   $2                   $22
Nombre 3	9			   $3                   $27
Nombre 4	5			   $4                   $20
Nombre 5	12			   $2                   $24
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio04_Nóminaempresa {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        System.out.print("Nombre de empleados:  ");
        String report = "";
        for (int i = 1; i <= 5; i++) {
            System.out.print("Nombre del empleado " + i + ": ");
            String nombre = tcl.nextLine();
            System.out.print("Días trabajados: ");
            int dias = tcl.nextInt();
            System.out.print("Costo del día: ");
            double costo = tcl.nextDouble();
            tcl.nextLine(); 
            double pago = dias * costo;
            report = report + nombre + "\t" + dias + "\t$" + costo + "\t$" + pago + "\n";
        }
            System.out.println("NOMBRE\tDÍASTRABAJADOS\tCOSTODELDÍA\tCANTIDADACANCELAR");
            System.out.print(report);
    }
}
