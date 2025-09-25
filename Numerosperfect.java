import java.util.Scanner;

public class numeroperf {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Escrib el numero queva revisar: ");
        int num = sc.nextInt();

        int suma = 0;
        for (int i = num / 2; i >= 1; i--) {
            if (num % i == 0) {
                suma += i;
            }
        }

        if (suma == num) {
            System.out.println(num + " es un nmero perfect");
        } else {
            System.out.println(num + " nooo lo es");
        }
        sc.close();
    }
}