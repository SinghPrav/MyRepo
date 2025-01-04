package Prepration.JAVA.javastream;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JavaCompareTo {
    public static void main(String[] args) {
        String[] strings = {"banana", "apple", "cherry", "fruit", "orange"};

        Arrays.sort(strings, (s1, s2) -> {
           int result = s1.compareTo(s2);
           return result;
        });


        for (String s : strings) {
            System.out.println(s);
        }
    }
}
