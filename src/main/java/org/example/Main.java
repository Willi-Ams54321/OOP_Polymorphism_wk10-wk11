package org.example;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        /*Book book = new Book("Java Programming", 45.00, "John Smith");
        Product product = new Book("Java Programming", 45.00, "John Smith");
        System.out.println(book.toString());
        System.out.println(product.toString());
        System.out.println(book.getAuthor());
        //System.out.println(product.getAuthor());

        Product item = new Book("Java Programming", 45.00, "John Smith");
        System.out.println(item);
        item = new Software("Video Editor", 80.00, "Annual");
        System.out.println(item);*/

        /*ArrayList<Product> products = new ArrayList<>();
        products.add(new Book("Java Programming", 45.00, "John Smith"));
        products.add(new Software("Video Editor", 80.00, "Annual"));
        products.add(new Product("Notebook", 10.00));
        for (Product product : products) {
            System.out.println(product);
            System.out.printf("Final price: %.2f%n", product.calculatePrice());
        }*/

                ProductService service = new ProductService();
                service.addProduct(new Book("Java Programming", 45.00, "John Smith"));
                service.addProduct(new Software("Video Editor", 80.00, "Annual"));
                service.addProduct(new Product("Notebook", 10.00));
                service.addProduct(new Electronics("Headphones", 100.00, 24));
                service.addProduct(new Electronics("E-Sim", 20.00, 12));
                service.displayProducts();
                System.out.printf("Total: %.2f%n", service.calculateTotal());

    }
}