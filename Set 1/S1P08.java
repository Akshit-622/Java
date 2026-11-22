import java.util.Scanner;

public class S1P08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n=sc.nextInt();
        int a=0;
        int b=1;
        int next=0;
        for (int i = 0; i < n; i++) {
            next=a+b;
            System.out.print(a+" ");
            a=b;
            b=next;
        }
        sc.close();
    }
}
