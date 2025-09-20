
import java.util.Arrays;

    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jocho
 */
public class insertionSort {
    public void insertionSortPasoaPaso(int[] arr) {
        System.out.println("Arreglo inicial: " + Arrays.toString(arr));

        for (int i = 1; i < arr.length; i++) {
            int ObjectoComparado = arr[i];
            int j = i - 1;

            System.out.println();
            System.out.println("Iteración i=" + i + ", ObjectoComparado=" + ObjectoComparado);
            System.out.println("Antes de desplazamientos: " + Arrays.toString(arr));

            
            while (j >= 0 && arr[j] > ObjectoComparado) {
                arr[j + 1] = arr[j];
                System.out.println("  Desplazamiento: " + Arrays.toString(arr)
                                   + " (mueve " + arr[j] + " a la posición " + (j + 1) + ")");
                j--;
            }

           
            arr[j + 1] = ObjectoComparado;
            System.out.println("Después de insertar el ObjectoComparado: " + Arrays.toString(arr));
        }

        System.out.println();
        System.out.println("Array ordenado: " + Arrays.toString(arr));
    }
}

