import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FindFrequency {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3, 3);

        Map<Integer, Long> frequency = nums.stream().collect(Collectors.groupingBy(n-> n, Collectors.counting()));

        System.out.println(frequency);
    }
}
