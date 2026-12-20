
import java.util.Scanner;

/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la medía aritmética.

int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Romero Aarón, Lozano Mateo.
 * @version 1.0
 */

public class Ejercicio04_MediaAritm {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, arriba = 0, abajo = 0;
        double promedio = 0;
        for (int num : arreglo) {
            sumatoria += num;
        }
        promedio = sumatoria / arreglo.length;
        for (int num : arreglo){
        if (num > promedio){
            arriba++;
            }else if (num < promedio)
            abajo++;
        }
        System.out.println("La media aritmética es de: " + promedio);
        System.out.println("Y la cantidad de números que estan arriba son: "
               + arriba);
        System.out.println("La cantidad de números que estan por debajo de la"
                + " media son: " + abajo);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
La media aritmética es de: 9.0
Y la cantidad de números que estan arriba son: 8
La cantidad de números que estan por debajo de la media son: 4
BUILD SUCCESSFUL (total time: 1 second)
 */