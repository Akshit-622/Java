
abstract class Shape {
    public Shape() {}

    public abstract double area();
    public abstract double perimeter();

    public double compareArea(Shape other) {
        if (this.area() > other.area()) {
            return 1.0;
        } else if (this.area() < other.area()) {
            return -1.0;
        } else {
            return 0.0;
        }
    }

    public double compareArea(double targetArea) {
        if (this.area() > targetArea) {
            return 1.0;
        } else if (this.area() < targetArea) {
            return -1.0;
        } else {
            return 0.0;
        }
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    public Circle() {
        super();
        radius = 1;
    }

    @Override
    public double area() {
        return (3.14 * radius * radius);
    }

    @Override
    public double perimeter() {
        return (2 * 3.14 * radius);
    }
}

class Rectangle extends Shape {
    private double lenght, breadth;

    public Rectangle(double lenght, double breadth) {
        super();
        this.lenght = lenght;
        this.breadth = breadth;
    }

    public Rectangle() {
        super();
        lenght = 1;
        breadth = 1;
    }

    @Override
    public double area() {
        return (lenght * breadth);
    }

    @Override
    public double perimeter() {
        return (2 * (lenght + breadth));
    }
}

class Triangle extends Shape {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Triangle() {
        a = 1;
        b = 1;
        c = 1;
    }

    @Override
    public double area() {
        double s = (a + b + c) / 2.0;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        return area;
    }

    @Override
    public double perimeter() {
        return (a + b + c);
    }
}

void main() {
    Shape[] arr = {
        new Circle(5.0),
        new Rectangle(4.0, 6.0),
        new Rectangle(7.0, 6.0),
        new Triangle(3.0, 4.0, 5.0)
    };

    System.out.println("Circle vs Square: " +
        arr[0].compareArea(arr[2]));

    System.out.println("Rectangle vs 24.0: " +
        arr[1].compareArea(24));

    // Sorting in descending order of area
    for (int i = 0; i < arr.length - 1; i++) {
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[i].area() < arr[j].area()) {
                Shape temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }

    System.out.println("\nShapes sorted by descending area:");

    for (int i = 0; i < arr.length; i++) {
        System.out.println("AREA: " + arr[i].area());
        System.out.println("PERIMETER: " + arr[i].perimeter());
    }
}
