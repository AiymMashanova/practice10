import java.util.*;
import java.util.stream.*;

public class Main4 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 3, 3, 6, 6, 8, 10, 10);

        List<Integer> unique = nums.stream()
                .distinct()
                .toList();

        System.out.println("Original: " + nums);
        System.out.println("Without duplicates: " + unique);
    }
}