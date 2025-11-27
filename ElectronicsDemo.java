// Parent class
class Product {
    int productId;

    Product(int productId) {
        this.productId = productId;
    }

    void showDetails() {
        System.out.println("Product ID: " + productId);
    }
}

// Subclass
class Electronics extends Product {
    int warrantyYears;

    Electronics(int productId, int warrantyYears) {
        super(productId);            // calling parent constructor
        this.warrantyYears = warrantyYears;
    }

    @Override
    void showDetails() {
        super.showDetails();  // calling parent showDetails()
        System.out.println("Warranty: " + warrantyYears + " years");
    }
}

// Test class
public class ElectronicsDemo {
    public static void main(String[] args) {
        Electronics e = new Electronics(101, 2);
        e.showDetails();
    }
}
