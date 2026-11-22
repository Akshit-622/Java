
import java.util.Scanner;

public class S1P10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, r;

        System.out.print("Enter two numbers: ");
        a = sc.nextInt();
        b = sc.nextInt();

        while (b != 0) {
            r = a % b;
            a = b;
            b = r;
        }

        System.out.println("Output = " + a);

        sc.close();
    }
}
