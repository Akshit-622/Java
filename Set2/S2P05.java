import java.util.HashMap;

class CatalogueProduct {
    private int id, quantity;
    private String name;
    private double price;

    CatalogueProduct(int id, String name, double price, int quantity) {
        this.id = id; this.name = name; this.price = price; this.quantity = quantity;
    }
    void updatePrice(double price) {
        if (price >= 0) this.price = price;
        else System.out.println("Invalid price.");
    }
    void display() {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Price: "+price);
        System.out.println("Quantity: "+quantity);
    }
}

class Catalogue {
    private HashMap<Integer, CatalogueProduct> products = new HashMap<>();

    void add(CatalogueProduct p, int id) {
        if (products.containsKey(id)) System.out.println("Product ID already exists.");
        else products.put(id, p);
    }
    void search(int id) {
        CatalogueProduct p = products.get(id);
        if (p == null) System.out.println("Product not found.");
        else p.display();
    }
    void updatePrice(int id, double price) {
        CatalogueProduct p = products.get(id);
        if (p == null) System.out.println("Product not found.");
        else p.updatePrice(price);
    }
    void remove(int id) {
        if (products.remove(id) == null) System.out.println("Product not found.");
    }
    void displayAll() { for (CatalogueProduct p : products.values()) p.display(); }
}

void main() {
    Catalogue c = new Catalogue();
    c.add(new CatalogueProduct(101, "Keyboard", 800, 10), 101);
    c.add(new CatalogueProduct(102, "Mouse", 400, 20), 102);
    c.add(new CatalogueProduct(101, "Duplicate", 700, 2), 101);
    c.search(102);
    c.updatePrice(102, 450);
    c.remove(101);
    c.displayAll();

}
