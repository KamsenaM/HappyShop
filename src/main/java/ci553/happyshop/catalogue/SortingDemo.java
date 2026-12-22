package ci553.happyshop.catalogue;

import ci553.happyshop.catalogue.Product;
import java.util.ArrayList;
import java.util.Collections;

public class SortingDemo {
    private static ArrayList <Product> SampleList(){
        ArrayList<Product> list = new ArrayList<>();
        list.add(new Product("0003", "DAB Radio", "0003.jpg", 29.99, 5));
        list.add(new Product("0001", "Smart Watch", "0001.jpg", 89.50, 12));
        list.add(new Product("0002", "USD drive", "0002.jpg", 6.99, 40));
        return list;
    }

    private static void printList(String title,ArrayList<Product> list){
        System.out.println("+===***=== " + title + " ===***===+");
        for (Product p : list) {
            System.out.println(p.getProductId() + " | £" + p.getUnitPrice() + " | " + p.getProductDescription());
        }
        System.out.println();
    }

    // Comparable demo - this will sort by the product ID
    private static void demoComparable(){
        ArrayList<Product> list = SampleList();
        printList("Before - the original order of the list", list);
        Collections.sort(list);
        printList("After - Comparable sort by ProductID", list);
    }

    public static void main(String[] args){
        System.out.println("-----------Demo 1: Comparable sorting----------");
        demoComparable();
    }
}
