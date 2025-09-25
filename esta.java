/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package estadisticanum;

/**
 *
 * @author Sala 101
 */

import java.util.Scanner;

public class Estadisticanum {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner tec = new Scanner(System.in);

        // aca guardo los numeros q pida el usurio
        int[] nums = new int[5];
        int suma = 0;

        // pedir los 5 num rapidin
        for(int i = 0; i<5; i++){
            System.out.print("pone el num " + (i+1) + ": ");
            nums[i] = tec.nextInt();
            suma = suma + nums[i];
        }

        // asumo q el primero es el max y min x ahora
        int masgrande = nums[0];
        int maschico = nums[0];

        for(int n : nums){
            if(n > masgrande){
                masgrande = n;
            }
            if(n < maschico){
                maschico = n;
            }
        }

        double prom = (double) suma / 5;

        // muestro los result
        System.out.println("Mayor es: " + masgrande );
        System.out.println("menor es: " + maschico );
        System.out.println("promedio es: " + prom );

    }

}
