package Prepration.codepractise.streamsapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Mapping {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Apple", "Banana", "Orange", "Guava");
        List<Integer> res = list.stream().collect(Collectors.mapping(i-> i.length(), Collectors.toList()));
        System.out.println(res);

    }
}
