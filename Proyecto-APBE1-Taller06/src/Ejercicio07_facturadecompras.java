import java.util.Scanner;

/**
 * Ejercicio 07: Factura de compras.
 * Una empresa de comercializacion de computadoras realiza
 * el proceso de venta haciendo un descuento por tipo de cliente:
 * Cliente tipo 1: descuento del 10%.
 * Cliente tipo 2: descuento del 20%.
 * Otro tipo de cliente: no hay descuento.
 * Generar un proceso que permita ingresar 7 ventas.
 * Por cada venta solicitar el nombre del cliente, costo de
 * la computadora y tipo de cliente.
 * Presentar el reporte de ventas.
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio07_facturadecompras {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String reporte = "";

        for (int i = 1; i <= 7; i++) {
            System.out.print("Nombre del cliente: ");
            String nombre = tcl.nextLine();

            System.out.print("Costo de computadora: ");
            double costo = tcl.nextDouble();

            System.out.print("Tipo de cliente: ");
            int tipo = tcl.nextInt();
            tcl.nextLine();

            double descuento = 0;

            if (tipo == 1) {
                descuento = costo * 0.10;
            } else if (tipo == 2) {
                descuento = costo * 0.20;
            }

            double total = costo - descuento;

            reporte = reporte + nombre
                    + ", cliente tipo " + tipo
                    + ", precio $" + costo
                    + ", descuento $" + descuento
                    + ", total $" + total + "\n";
        }

        System.out.println("Reporte de ventas");
        System.out.print(reporte);
    }
}