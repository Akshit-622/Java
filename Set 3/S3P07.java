class Animal{
    public Animal reproduce(){System.out.println("Base class Method");return new Animal();}
    public void sound(){System.out.println("Animal Sounds!");}
}
class Dog extends Animal{
    @Override public Dog reproduce(){System.out.println("Derived Class Method");return new Dog();}
    @Override public void sound(){System.out.println("DOg Barks!!");}
}
void main(){
    Animal a=new Dog();
    a.reproduce();
    a.sound();
    Dog d=new Dog();
    d.reproduce();
    d.sound();
}