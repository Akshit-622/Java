class Calculator{
    public int calculate(int a,int b){return a+b;}
    public double calculate(double a,double b){return a+b;}
    public long calculate(long a,long b){return a+b;}
    public double calculate(int a, double b){return a+b;}
}
void main(){
    Calculator c1=new Calculator();
    System.out.println(+c1.calculate(10, 20));
    System.out.println(+c1.calculate(19.9, 23.1f));
    System.out.println(+c1.calculate(19L, 50L));
    System.out.println(+c1.calculate(10, 1000000));
    System.out.println(c1.calculate(10.0, 20.0));
    System.out.println(c1.calculate(10, 20));
    System.out.println(c1.calculate(10, 20.5f));
}
