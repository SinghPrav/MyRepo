package Prepration.codepractise.streamsapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountingBy {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Apple", "Banana", "Orange", "Guava");
        long count = list.stream().distinct().count();
                //.collect(Collectors.counting());

        System.out.println("Count: "+count);
    }
}
