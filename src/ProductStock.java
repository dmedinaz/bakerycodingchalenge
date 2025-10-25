import java.util.HashMap;
import java.util.Map;

public class ProductStock {

    private Map<String, Product> dictProduct;

    public ProductStock() {
        this.dictProduct = new HashMap<>();

        // Add available products
        Product stroopwafel = new Product("Stroopwafel", 2.50, 30);
        this.dictProduct.put(stroopwafel.getName(), stroopwafel);
        Product krantjebrood = new Product("Krantjebrood", 3.00, 20);
        this.dictProduct.put(krantjebrood.getName(), krantjebrood);
        Product koffie =  new Product("Koffie", 2.00, 40);
        this.dictProduct.put(koffie.getName(), koffie);
        Product croissant =  new Product("Croissant", 1.50, 25);
        this.dictProduct.put(croissant.getName(), croissant);
    }

    public void addStock(String name, int quantity) {
        Product toAdd = this.dictProduct.get(name);
        toAdd.addStock(quantity);

        System.out.println("New stock: " + toAdd.getStock());
    }

    public Product getProduct(String name) {
        return this.dictProduct.get(name);
    }
}
