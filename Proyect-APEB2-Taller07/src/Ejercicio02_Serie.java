
import java.util.Scanner;

/**
 * Ejercicio 02: Escriba un programa que permita presentar la siguiente serie:

1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos 
 * @author Romero Aarón, Lozano Mateo.
 * @version 1.0
 */

public class Ejercicio02_Serie {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim, a = 0, b = 1, fib = 1, numrs = 2, contP = 1;
        boolean esPrimo;

        System.out.print("Deme el límite: "); 
        lim = tcl.nextInt();

        while (contP <= lim) {
            esPrimo = true; 

            for (int i = 2; i < numrs; i++) {
                if (numrs % i == 0) {
                    esPrimo = false;
                    break;
                }
            }

            if (esPrimo) {
                System.out.print(fib + "/" + numrs);
                if (contP < lim) {
                    System.out.print(", ");
                }
                
                fib = a + b;
                a = b;
                b = fib;
                contP++;
            }
            numrs++; 
        }
        System.out.println("");
    }
}


/***
 * EVIDENCIA DEL RUN:
 * run:
Deme el límite: 8
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19
BUILD SUCCESSFUL (total time: 4 seconds)
 */