package ci553.happyshop.catalogue;

import ci553.happyshop.catalogue.Product;
import java.util.Comparator;

// This is a comparator class that will sort products by their price and not the productID

public class PriceComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2){
        //compares the prices of the 2 products
        return Double.compare(p1.getUnitPrice(), p2.getUnitPrice());
    }
}
