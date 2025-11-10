import java.util.*;
import java.util.stream.*;

public class Main8 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5, 2, 8, 1, 9, 3, 7);

        List<Integer> sorted = nums.stream()
                .sorted()
                .toList();
        int secondSmallest = sorted.get(1);
        int secondLargest = sorted.get(sorted.size() - 2);

        System.out.println("Numbers: " + nums);
        System.out.println("2nd smallest: " + secondSmallest);
        System.out.println("2nd largest: " + secondLargest);
    }
}
