
import java.util.Arrays;
import java.util.Scanner;

/**
 * Ejercicio 03: Genera una aplicación que permita ingresar valores a un 
 * arreglo de cadenas. El arreglo almacena el número de elementos que el 
 * usuario lo disponga. Se puede plantear el escenario que se ingresen nombres 
 * de marcas de vehículos.

Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe 
* permitir ingresar ese número de elementos.

Considerar las siguientes excepciones, no se contabilizan dentro del número de 
* elementos, marcas que empiecen con las letras A, C, T.
 * @author Romero Aarón, Lozano Mateo.
 * @version 1.0
 */

public class Ejercicio03_Vehiculos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamanio = 0;
        String marca;
        System.out.print("Dame el tamaño: ");
        tamanio = tcl.nextInt();
        String marcas [] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while (true){
                System.out.println("Dame marca:");
                marca = tcl.next();
                char inicia = marca.charAt(0);
                if(inicia != 'A' && inicia != 'C' && inicia != 'T')
                    break;
                else 
                    System.out.println("ERROR MARCA");
            }
            marcas [i] = marca;
        }
        System.out.println("Marcas Validadas: " + Arrays.toString (marcas));
    }
}

/***
 * EVIDENCIA DEL RUN:
 *run:
Dame el tamaño: 9
Dame marca:
kia
Dame marca:
kia
Dame marca:
Toyota
ERROR MARCA
Dame marca:
susuki
Dame marca:
chevrolet
Dame marca:
Mazda
Dame marca:
BMW
Dame marca:
Ford
Dame marca:
RAM
Dame marca:
Ferrari
Marcas Validadas: [kia, kia, susuki, chevrolet, Mazda, BMW, Ford, RAM, Ferrari]
BUILD SUCCESSFUL (total time: 1 minute 28 seconds)

 */