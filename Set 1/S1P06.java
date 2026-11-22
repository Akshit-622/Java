import java.util.Scanner;

public class S1P06 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n=sc.nextInt();
        int flag=0;
        for (int i = 2; i < n; i++) {
            if (n%i==0) {
                flag=1;
                break;
            }
        }
        if (flag>0) {
            System.out.println("Not Prime Number");
        }
        else{
            System.out.println("Prime Number");
        }
        sc.close();
    }
}
