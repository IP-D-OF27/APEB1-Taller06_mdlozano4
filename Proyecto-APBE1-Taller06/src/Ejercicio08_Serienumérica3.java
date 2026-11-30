/**
 * Ejercicio 08: Serie numerica 3.
 * Generar e imprimir la siguiente serie y su sumatoria:
 *
 * -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)
 * -(1/7)+(1/8)-(1/9)+(1/10)
 *
 * @author Mateo lozano
 * @version 1.0
 */
public class Ejercicio08_Serienumérica3 {

    public static void main(String[] args) {
        double suma = 0;
        String serie = "";

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                suma = suma + (1.0 / i);
                serie = serie + "+(1/" + i + ")";
            } else {
                suma = suma - (1.0 / i);
                serie = serie + "-(1/" + i + ")";
            }
        }

        System.out.println(serie);
        System.out.println("Sumatoria: " + suma);
    }
}
