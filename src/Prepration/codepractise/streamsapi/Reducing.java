package Prepration.codepractise.streamsapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public class Reducing {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        int sum = list.stream().
                collect(Collectors.reducing(0, Integer::sum));
        System.out.println(sum);
    }
}
