/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author jocho
 */
public class insercionMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int[] data = {5, 2, 4, 6, 1, 3};

        insertionSort sort = new insertionSort();
        sort.insertionSortPasoaPaso(data);
    }
}

