package Prepration.codepractise.streamsapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Filtering {
    public static void main(String[] args) {
        int a[] = {-2, -2, -2, -1, -1, -1, 0, 0, 0, 2, 2, 2, 2};
       // List<Integer> list = java.util.Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> list = Arrays.stream(a).boxed().collect(Collectors.toList());
        //List<Integer> res =list.stream().collect(Collectors.filtering(i-> i%2==0, Collectors.toList()));
        List<Integer> res = list.stream().collect(Collectors.filtering(i-> i>0,
                Collectors.toList()));
        System.out.println(res);
    }
}
