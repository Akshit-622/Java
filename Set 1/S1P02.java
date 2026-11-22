import java.util.Scanner;

public class S1P02 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int n=sc.nextInt();
         System.out.print("Output: ");
        for (int i = 1; i <=n; i++) {
            if (i%2==0) {
                System.out.print(i+" ");
            }
        }
        sc.close();
    }
}
