package Prepration.codepractise.streamsapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Joining {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Apple", "Banana", "Orange", "Guava");
        String res = list.stream().collect(Collectors.joining(", ", "[","]"));
        System.out.println(res);
    }
}
