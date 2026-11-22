import java.util.Scanner;

public class S1P07 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n=sc.nextInt();
        int sum=0;
        while (n!=0) {
            int remainder=n%10;
            sum=sum+remainder;
            n=n/10;
        }
        System.out.println("Sum: "+sum);
        sc.close();
    }
}
