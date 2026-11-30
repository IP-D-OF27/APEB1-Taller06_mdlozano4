import java.util.Scanner;

/**
 * Ejercicio 01:  Realizar un programa Java que permita presentar en pantalla la 
 * siguiente secuencia: 1/10 2/11 3/12 4/13 5/14
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio02_Serienumérica1 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int contCiclo = 1;
        int numerador = 1, denominador =10;
        do {
            System.out.println(numerador + "/" + denominador);
          
            numerador ++;
            denominador ++;
            contCiclo++;
        } while (contCiclo <= 6);
    }
}
