
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 01: Adivina un número Dada la dinámica de juego computacional,
 * programar una solución que genere un número entero aleatorio entre 1-N, y
 * solicite al usuario lo adivine; dé pistas si es que el usuario falla,
 * advirtiendo la cantidad de intentos restantes Si es que no logra adivinar,
 * muestre el mensaje "GAME OVER".
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio01_AdivinaNumero {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int numAle = ale.nextInt(11);
        int numAdv = -1;
        int intentos = 1;
        System.out.print("Ingresa el número de intentos que deseas: ");
        int Intentos = tcl.nextInt();
        System.out.print("Adivina (0-10): ");
        
            while (intentos <= Intentos) {
            numAdv = tcl.nextInt();
            if (numAdv == numAle){ 
                System.out.print("Felicidades");
                break;
            }else        
                System.out.print("NO ADV");
            intentos++;
        }
        if (numAdv != numAle) {
            System.out.print("Gamer over");
            
        }
    }
}
