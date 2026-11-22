import java.util.Scanner;

public class S1P03 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int n=sc.nextInt();
        int sum=0;
        for (int i = 1; i <= n; i++) {
            sum+=i;
        }
        System.out.print("Sum: "+ sum);
        sc.close();
    }
}
