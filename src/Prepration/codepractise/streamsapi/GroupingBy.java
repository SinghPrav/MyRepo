package Prepration.codepractise.streamsapi;


import java.util.*;
import java.util.stream.*;

public class GroupingBy {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Apple", "Banana", "Orange", "Guava");
        Map<Integer, Long> res = list.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println(res);
        employeeGrouping();

    }



    private static void employeeGrouping() {
        List<Emp> customeList = new ArrayList<>();
        List<Add> addList = new ArrayList<>();
        Add add = new Add();
        add.setCity("Delhi");
        add.setName("South x");
        Add add1 = new Add();
        add1.setCity("Gurgaon");
        add1.setName("Sector4");
        addList.add(add);
        addList.add(add1);
        customeList.add(new Emp(1, "First", "flast", 10000, 101, addList));
        customeList.add(new Emp(2, "Second", "slast", 30000, 102, addList));
        customeList.add(new Emp(3, "Third", "tlast", 40000, 103, addList));
        customeList.add(new Emp(6, "Extra", "tlast", 70000, 103, addList));
        customeList.add(new Emp(4, "Fourth", "folast", 50000, 104, addList));
        customeList.add(new Emp(5, "Fifth", "fiflast", 60000, 105, addList));
        Map<Integer, List<Emp>> listMap = customeList.stream()
                .collect(Collectors.groupingBy(Emp::getSalary));
        System.out.println(listMap);

        //Collectingthen

        List<Integer> res = customeList.stream().
                collect(Collectors.collectingAndThen(Collectors.toSet(), setData-> setData.stream()
                                .map(Emp::getDepId).collect(Collectors.toList())
                        ));
        System.out.println(res);

    }
}
