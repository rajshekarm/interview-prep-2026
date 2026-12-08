package groupingBy;

import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class WordFrequency2 {
    public static void main(String[] args) {
        
        // FInd freq of words but map contains wordlength in descending order (longest first), 
        // and alphabetically when lengths are equal?


        List<String> words = List.of( "apple", "banana", "apple",
            "orange", "banana", "apple");
        words.stream()
        .collect(Collectors.groupingBy(str->str, 
                                    ()-> new TreeMap((s1, s2)-> Integer.compare(s2.length(), s1.length())), Collectors.counting())));
    }
}
