package Shop.JAVA;

import java.util.ArrayList;

public class ProductList {

    protected ArrayList<Product> products = new ArrayList<>();

    public void addproduct(Product poroduct) {
        products.add(poroduct);
    }
    public void removeProduct(int id) {
        //přesun vymazané knihy do vymazaných
        for (Product b : products) {
            if (b.getId() == id) {
                break;
            }
        }
        products.removeIf(b -> b.getId() == id);
    }


}
