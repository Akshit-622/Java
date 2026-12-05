class A{
    void show(Object x){System.out.println("A-Object");}
}
class B extends A{
    @Override public void show(Object x){System.out.println("B-Object");}
    void show(String x){System.out.println("B-String");}
}
void main(){
    A a=new B();
    a.show(a);
    String s = "Hello";
    Object obj = "Hello";

    a.show(s);
    a.show(obj);
    a.show(null);
}
