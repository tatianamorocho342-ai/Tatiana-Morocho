/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz5x5;
import java.util.Scanner;
/**
 *
 * @author SUPER USUARIO
 */
public class Matriz5x5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] matriz = new int[5][5];
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Ingreso de datos para la matriz 5x5 ---");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese valor para la posición [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        
        System.out.println("\nMatriz ingresada:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
               
                System.out.print(matriz[i][j] + "\t");
            }
         
            System.out.println();
        }
        
        sc.close();
    
    }
    
}
