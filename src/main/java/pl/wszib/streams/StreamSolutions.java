package pl.wszib.streams;

import pl.wszib.streams.model.Product;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamSolutions {

    /** Zadanie 1: tylko liczby parzyste, posortowane rosnąco. */
    public List<Integer> filterEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .sorted()
                .collect(Collectors.toList());
    }

    /** Zadanie 2: Elektronika > 1000 zł, cena malejąco, zwracamy nazwy. */
    public List<String> getExpensiveElectronics(List<Product> products) {
        return products.stream()
                .filter(p -> "Elektronika".equals(p.getCategory()))
                .filter(p -> p.getPrice() > 1000)
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .map(Product::getName)
                .collect(Collectors.toList());
    }
}
