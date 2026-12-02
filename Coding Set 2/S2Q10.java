import java.util.HashMap;

public class S2Q10 {
    static class Product {
        private int id;
        private String name;
        private double price;

        Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
    }

    static class CartItem {
        private Product product;
        private int quantity;

        CartItem(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getAmount() {
            return product.price * quantity;
        }

        public String getName() {
            return product.name;
        }
    }

    static class ShoppingCart {
        private HashMap<Integer, CartItem> items = new HashMap<>();

        public boolean addProduct(Product product, int quantity) {
            if (quantity <= 0)
                return false;
            CartItem item = items.get(product.id);
            if (item == null)
                items.put(product.id, new CartItem(product, quantity));
            else
                item.setQuantity(item.getQuantity() + quantity);
            return true;
        }

        public boolean updateQuantity(int id, int quantity) {
            if (quantity <= 0 || !items.containsKey(id))
                return false;
            items.get(id).setQuantity(quantity);
            return true;
        }

        public boolean removeProduct(int id) {
            return items.remove(id) != null;
        }

        public double getSubtotal() {
            double total = 0;
            for (CartItem item : items.values())
                total += item.getAmount();
            return total;
        }

        public void display() {
            System.out.printf("%-15s %8s %12s%n", "Product", "Quantity", "Amount");
            for (CartItem item : items.values()) {
                System.out.printf("%-15s %8d %12.2f%n",
                        item.getName(), item.getQuantity(), item.getAmount());
            }
            double subtotal = getSubtotal();
            double rate = subtotal >= 5000 ? 0.10 : subtotal >= 1000 ? 0.05 : 0;
            double discount = subtotal * rate;
            System.out.println("----------------------------------");
            System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
            System.out.printf("Discount (%.0f%%): %14.2f%n", rate * 100, discount);
            System.out.printf("%-24s %12.2f%n", "Final Amount:", subtotal - discount);
        }
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product(1, "Keyboard", 800), 2);
        cart.addProduct(new Product(2, "Mouse", 700), 1);
        cart.display();
    }
}
