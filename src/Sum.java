import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Бірінші санды енгізіңіз: ");
        double a = sc.nextDouble();
        System.out.print("Екінші санды енгізіңіз: ");
        double b = sc.nextDouble();
        double sum = a + b;
        System.out.println("Қосынды: " + a + " + " + b + " = " + sum);
        sc.close();
    }
}
