import java.util.*;
import java.util.stream.*;

public class Main2 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "Stream", "Example");
        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .toList();

        List<String> lower = words.stream()
                .map(String::toLowerCase)
                .toList();

        System.out.println("Original: " + words);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
    }
}