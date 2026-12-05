import java.util.*;

class Product1 {
    int pid;
    String title;
    double rate;

    Product1(int id, String title, double rate) {
        pid = id;
        this.title = title;
       this.rate = rate;
    }
}

class CarateItem {
    Product1 goods;
    int count;

    CarateItem(Product1 g, int cnt) {
        goods = g;
        count = cnt;
    }
}

class ShoppingCarate {
    private HashMap<Integer, CarateItem> basket = new HashMap<>();

    void addProduct(Product1 product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        if (basket.containsKey(product.pid)) {
            basket.get(product.pid).count += quantity;
        } else {
            basket.put(product.pid, new CarateItem(product, quantity));
        }

        System.out.println(product.title + " added to carate.");
    }

    void updateQuantity(int key, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }

        if (basket.containsKey(key)) {
            basket.get(key).count = quantity;
            System.out.println("Quantity updated.");
        } else {
            System.out.println("Product not found.");
        }
    }

    void removeProduct(int key) {
        if (basket.containsKey(key)) {
            basket.remove(key);
            System.out.println("Product with id: " + key + " removed.");
        } else {
            System.out.println("Product not found.");
        }
    }

    void displayCarate() {
        double sum = 0;

        System.out.println("\nProduct\t\tQuantity\tAmount");

        for (CarateItem line : basket.values()) {
            double lineTotal = line.goods.rate * line.count;

            sum += lineTotal;

            System.out.println(line.goods.title + "\t\t" +
                    line.count + "\t\t" +
                    String.format("%.2f", lineTotal));
        }

        double rebate = 0;

        if (sum >= 5000) {
            rebate = sum * 0.10;
        } else if (sum >= 1000) {
            rebate = sum * 0.05;
        }

        double payable = sum - rebate;

        System.out.println("----------------------------------");

        System.out.printf("Subtotal: %.2f%n", sum);

        System.out.printf("Discount: %.2f%n", rebate);

        System.out.printf("Final Amount: %.2f%n", payable);
    }
}

void main() {
        Product1 item1 = new Product1(1, "Keyboard", 6500);
        Product1 item2 = new Product1(2, "Mouse", 1700);
        Product1 item3 = new Product1(3, "Monitor", 13000);

        ShoppingCarate trolley = new ShoppingCarate();

        trolley.addProduct(item1, 20);
        trolley.addProduct(item2, 11);
        trolley.addProduct(item3, 13);

        trolley.addProduct(item2, 3);

        trolley.updateQuantity(2, 5);

        trolley.removeProduct(3);

        trolley.displayCarate();
    
}