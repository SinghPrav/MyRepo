package Prepration.codepractise.streamsapi;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class IndentityMap {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Apple", "Banana", "Orange", "Guava");
        Map<String, Integer> res =list.stream().
                collect(Collectors.toMap(Function.identity(), i-> i.length()));
        System.out.println(res);
    }
}
