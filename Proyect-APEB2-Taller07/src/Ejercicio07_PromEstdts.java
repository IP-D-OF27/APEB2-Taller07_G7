
import java.util.Random;
import java.util.Scanner;

/**
 * Ejercicio 07: El primer ciclo paralelo C, cuenta con 24 estudiantes, 
 * de los cuales al finalizar el ciclo, la Dirección de la carrera de 
 * Computación a solicitado las siguientes estadísticas en función a los 
 * promedios obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices, 
 * y para el promedio por estudiante, no ingrese el valor, si se debe 
 * autogenerar).

Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja.
 * @author Romero Aarón, Lozano Mateo.
 * @version 1.0
 */

public class Ejercicio07_PromEstdts {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int lim = 24;
        double prom = 0;
        int Notas[]=new int [lim];
        int notaMayor = Notas[0];
        int notaMenor = Notas[0];
        int posMejor = 0;
        int posMenor = 0;
        String mayores = "";
        String menores = "";
        for (int i = 0; i < lim; i++) {
            prom += Notas[i]= ale.nextInt(11);
        }
            double resultado = prom / lim;
            System.out.printf("-El promedio total de los estudiantes del "
                    + " paralelo 'C' es: %.2f\n ", resultado ,"\n");

        for (int j = 0; j < lim; j++) {
            if (Notas[j] > resultado) {
            mayores += "Estudiante " + (j + 1) + " con Nota: " + Notas[j] 
                    + "\n";
            } else if (Notas[j] < resultado) {
            menores += "Estudiante " + (j + 1) + " con Nota: " + Notas[j] +
                    "\n";
            }
        }       
        for (int i = 1; i < lim; i++) {
            if (Notas[i] > notaMayor) {
            notaMayor = Notas[i];
            posMejor = i;
            }
            if (Notas[i] < notaMenor) {
            notaMenor = Notas[i];
            posMenor = i;
            }
        }   

    System.out.println("=============================================");
    System.out.println("-Estudiantes con nota MAYOR al promedio :\n");
    System.out.print(mayores);
    System.out.println("=============================================");

    System.out.println("-Estudiantes con nota MENOR al promedio:\n ");
    System.out.print(menores);
    System.out.println("=============================================");
    System.out.println("Mejor nota: Estudiante " + (posMejor + 1) + " con " 
            + notaMayor);
    System.out.println("Peor nota: Estudiante " + (posMenor + 1) + " con " 
            + notaMenor);
}
    }

/***
 * EVIDENCIA DEL RUN:
 * run:
-El promedio total de los estudiantes del  paralelo 'C' es: 4,96
 =============================================
-Estudiantes con nota MAYOR al promedio :

Estudiante 2 con Nota: 9
Estudiante 3 con Nota: 9
Estudiante 4 con Nota: 7
Estudiante 8 con Nota: 10
Estudiante 9 con Nota: 6
Estudiante 10 con Nota: 9
Estudiante 12 con Nota: 8
Estudiante 15 con Nota: 8
Estudiante 16 con Nota: 8
Estudiante 17 con Nota: 5
Estudiante 18 con Nota: 6
Estudiante 21 con Nota: 5
=============================================
-Estudiantes con nota MENOR al promedio:
 
Estudiante 1 con Nota: 2
Estudiante 5 con Nota: 4
Estudiante 6 con Nota: 2
Estudiante 7 con Nota: 4
Estudiante 11 con Nota: 4
Estudiante 13 con Nota: 4
Estudiante 14 con Nota: 3
Estudiante 19 con Nota: 2
Estudiante 20 con Nota: 1
Estudiante 22 con Nota: 1
Estudiante 23 con Nota: 0
Estudiante 24 con Nota: 2
=============================================
Mejor nota: Estudiante 8 con 10
Peor nota: Estudiante 1 con 0
BUILD SUCCESSFUL (total time: 1 second)
 */