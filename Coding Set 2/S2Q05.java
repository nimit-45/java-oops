import java.util.HashMap;
import java.util.Map;

public class S2Q05 {
    static class Product {
        private int id;
        private String name;
        private double price;
        private int quantity;

        Product(int id, String name, double price, int quantity) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public int getId() {
            return id;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public void display() {
            System.out.println(id + " | " + name + " | " + price + " | " + quantity);
        }
    }

    static class Catalogue {
        private HashMap<Integer, Product> products = new HashMap<>();

        public boolean addProduct(Product product) {
            int id = product.getId();
            if (products.containsKey(id))
                return false;
            products.put(id, product);
            return true;
        }

        public Product findProduct(int id) {
            return products.get(id);
        }

        public boolean removeProduct(int id) {
            return products.remove(id) != null;
        }

        public boolean updatePrice(int id, double price) {
            Product product = products.get(id);
            if (product == null || price < 0)
                return false;
            product.setPrice(price);
            return true;
        }

        public void displayAll() {
            for (Map.Entry<Integer, Product> entry : products.entrySet()) {
                entry.getValue().display();
            }
        }
    }

    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();
        catalogue.addProduct(new Product(1, "Keyboard", 1600, 12));
        catalogue.addProduct(new Product(2, "Mouse", 700, 20));
        System.out.println("Product with ID 1:");
        Product product = catalogue.findProduct(1);
        if (product != null)
            product.display();
        catalogue.updatePrice(2, 750);
        catalogue.removeProduct(1);
        System.out.println("Products:");
        catalogue.displayAll();
    }
}
// HashMap provides average O(1) lookup by key,
// whereas searching an ArrayList generally takes O(n) time
