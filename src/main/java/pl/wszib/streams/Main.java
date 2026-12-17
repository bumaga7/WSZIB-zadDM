package pl.wszib.streams;

import pl.wszib.streams.model.Product;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        StreamSolutions solutions = new StreamSolutions();

        // ---------- Zadanie 1 ----------
        List<Integer> numbers = Arrays.asList(15, 8, 23, 4, 42, 16, 11, 30, 7, 19, 2, 35, 28, 13, 6);
        System.out.println("=== Zadanie 1 ===");
        System.out.println(solutions.filterEvenNumbers(numbers));

        // ---------- Zadanie 2 ----------
        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00)
        );
        System.out.println("\n=== Zadanie 2 ===");
        System.out.println(solutions.getExpensiveElectronics(products));
    }
}
