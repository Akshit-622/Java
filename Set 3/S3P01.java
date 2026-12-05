class Person{
    private String name;
    public Person(String name){System.out.println("Person Constructor Running...");this.name=name;}
    public void Display(){System.out.println("Name: "+name);}
}
class Employee extends Person{
    private int id;
    public Employee(String name,int id){super(name);System.out.println("Employee Consructor Running...");this.id=id;}
    public void Display(){super.Display();System.out.println("ID: "+id);}
}
class Developer extends Employee{
    private String lang;
    private String project_name;
    public Developer(String name,int id,String lang,String project_name){super(name, id);System.out.println("Developer Constructor Running...");this.lang=lang;this.project_name=project_name;}
    public void Display(){super.Display();System.out.println("Language: "+lang);System.out.println("Project Name: "+project_name);}
}
void main(){
    Developer d=new Developer("abc", 101, "java", "Database");
    System.out.println("-----Displaying Details-----.");
    d.Display();
}

