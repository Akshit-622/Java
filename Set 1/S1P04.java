import java.util.Scanner;

public class S1P04 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n=sc.nextInt();
        int rev_no=0;
        while (n!=0) {
            int remainder=n%10;
            rev_no=rev_no*10+remainder;
            n=n/10;
        }
        System.out.print("Reversed Number: "+ rev_no);
        sc.close();
    }
}
