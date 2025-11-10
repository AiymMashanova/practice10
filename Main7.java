import java.util.*;
import java.util.stream.*;

public class Main7 {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(3, 8, 15, 2, 9, 20);

        int max = nums.stream()
                .max(Integer::compare)
                .orElse(0);

        int min = nums.stream()
                .min(Integer::compare)
                .orElse(0);

        System.out.println("Numbers: " + nums);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}