import java.util.Scanner;

public class S1P09 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int n=sc.nextInt();
        int x=0;
        int y=0;
        while (y<n) {
            x=0;
            while (x<=y) {
                System.out.print("*");
                x++;
            }
            y++;
            System.out.println();
        }
        sc.close();
    }
}
