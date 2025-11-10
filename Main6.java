import java.util.*;
import java.util.stream.*;

public class Main6 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("Banana", "Apple", "Cherry", "Date");

        List<String> asc = words.stream()
                .sorted()
                .toList();

        List<String> desc = words.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println("Ascending: " + asc);
        System.out.println("Descending: " + desc);
    }
}