package ie.atu.lab9;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        /*Book book = new Book("Java Programming", 45.00, "John Smith");
        Invoice invoice = new Invoice("INV-1001", 75.0);
        System.out.println(book.getDisplayText());
        System.out.println(invoice.getDisplayText());

        Printable first = new Book("Java Programming", 45.00, "John Smith");
        Printable second = new Invoice("INV-1001", 75.0);
        System.out.println(first.getDisplayText());
        System.out.println(second.getDisplayText());
        System.out.println(first.calculatePrice());*/

        ArrayList<Printable> items = new ArrayList<>();
        items.add(new Book("Java Programming", 45.00, "John Smith"));
        items.add(new Invoice("INV-1001", 75.0));
        items.add(new Book("OOP Explained", 30.00, "Jane Murphy"));
        items.add(new Customer("Alex Murphy", "alex@example.com"));
        DisplayService service = new DisplayService();
        service.displayAll(items);

    }
}
