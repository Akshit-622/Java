import java.util.Scanner;
class Vehicle{
    public void  calculateRent(int days){System.out.println("Vehicle Rent: "+days*500);};
}
class Car extends Vehicle{
    @Override public void calculateRent(int days){System.out.println("Car Rent :"+days*1000);}
}
class LuxuryCar extends Vehicle{
    @Override public void calculateRent(int days){System.out.println("Luxury Car Rent :"+days*10000);}
}
void main(){
    LuxuryCar c1=new LuxuryCar();
    Car c2=new Car();
    Vehicle c3=new Vehicle();
    Vehicle[] arr=new Vehicle[]{c1,c2,c3};
    int days;
    System.out.println("Enter Days: ");
    Scanner sc=new Scanner(System.in);
    days=sc.nextInt();
    for (int i = 0; i < arr.length; i++){arr[i].calculateRent(days);}
    sc.close();
}