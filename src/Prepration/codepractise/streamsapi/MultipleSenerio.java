package Prepration.codepractise.streamsapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MultipleSenerio {
    public static void main(String[] args) {





        int[][] twoDArray = {{1, 2, 3}, {4, 5}, {6, 7, 8, 9}};
        List<List<Integer>> list = new ArrayList<>();

        for (int[] array : twoDArray) {
            List<Integer> sublist = new ArrayList<>();
            for (int num : array) {
                sublist.add(num);
            }
            list.add(sublist);
        }


        List<Integer> list1 = list.stream().flatMap(s -> s.stream()).collect(Collectors.toList());
        System.out.println("->>>>>>>>>>>>>"+list1);
        int[] flattenedArray = Arrays.stream(twoDArray)
                .flatMapToInt(Arrays::stream)
                .toArray();

        System.out.println(Arrays.toString(flattenedArray));


        int [] a = {5,2,8,3,1,1};
        //Second smallest
        int secondSmall = Arrays.stream(a).distinct().sorted().skip(1).findFirst().getAsInt();
        System.out.println("Second smallest: "+secondSmall);

        int [] b = {9,2,8,6,1};
        //Common elements smallest
        System.out.println("*************************** ");

        List<Integer> comons = Arrays.stream(a).filter(num-> Arrays.stream(b).anyMatch(secNum-> secNum==num)).
                boxed().collect(Collectors.toList());
        System.out.println("Common:  "+comons);

        // In place reverse

        int [] c = {1,2,3,4,5,6};
        System.out.println("*************************** ");
        IntStream.range(0, c.length/2).forEach(i->{
            int temp = c[i];
            c[i] = c[c.length-i-1];
            c[c.length-i-1] = temp;
        });
        System.out.println("revres:  "+ Arrays.toString(c));
        System.out.println("*************************** ");
        String [] st = {"Apple","Banana", "Avocado","Orange"};
        int lengthOfSt = Arrays.stream(st).mapToInt(i-> i.length()).max().getAsInt();
        System.out.println("Max :"+ lengthOfSt);


    }
}
