package fibonasi;

import java.util.Scanner;

public class fiibonacci {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el numro para la serie fibonaci");
        int num = sc.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 0; i <= num; i++) {
            System.out.println(a + " "); 
            int suma = a + b;
            a = b;
            b = suma;
        }

        System.out.println("fin de la serie fibonasi ");

        sc.close();
    }
}
