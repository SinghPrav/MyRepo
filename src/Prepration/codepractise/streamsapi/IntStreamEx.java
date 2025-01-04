package Prepration.codepractise.streamsapi;

import java.util.stream.IntStream;

public class IntStreamEx {
    public static void main(String[] args) {
        IntStream.range(0, 10)
                .mapToObj(i-> i%2 == 0?"Even number":"Odd number")
                .forEach(System.out::println);
    }
}
