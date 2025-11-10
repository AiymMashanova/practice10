import java.util.*;
import java.util.stream.*;

public class Main5 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aiym", "Togzhan", "Alua", "Dina");

        char letter = 'A';
        long count = names.stream()
                .filter(name -> name.startsWith(String.valueOf(letter)))
                .count();

        System.out.println("Names: " + names);
        System.out.println("Count starting with '" + letter + "': " + count);
    }
}
