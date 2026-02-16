package Prepration.codepractise.streamsapi;

import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class DuplicateInStream {
    public static void main(String[] args) {
        List<Emp> customeList = EmployeeList.employeeGrouping();
        bySet(customeList);
        byGrouping(customeList);
        byFrequency(customeList);
        byDistict(customeList);
        parellelStream(customeList);
    }
    static void bySet(List<Emp> customeList){
        List<String> names = customeList.stream().
                map(fName-> fName.getFirstName()).collect(Collectors.toList());
        Set<String> unique = new HashSet<>();
        Set<String> duplicates = names.stream()
                .filter(nm-> !unique.add(nm))
                .collect(Collectors.toSet());
        System.out.println("Set: "+ duplicates);

        int [] nums = {2,3,4,5,6,3,2};
        //Unique and duplicates
        List<Integer> list=Arrays.stream(nums).boxed().collect(Collectors.toList());
        Set<Integer> duplicatess=list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
                .filter(entry->entry.getValue()>1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println("--------"+duplicatess);
    }
    static void byGrouping(List<Emp> customeList){
        List<String> names = customeList.stream().
                map(fName-> fName.getFirstName()).collect(Collectors.toList());

        Map<String, Long> duplicates = names.stream()
                .collect(Collectors.groupingBy(java.util.function.Function.identity(),
                        Collectors.counting()));
        System.out.println("Grouping:----- "+ duplicates);

       Set<String> mapOFKeys= duplicates.entrySet().stream().filter(entry-> entry.getValue()>1)
                .map(entry-> entry.getKey()).collect(Collectors.toSet());
        System.out.println("Entry set:-------- "+ mapOFKeys);

    }

    static void byFrequency(List<Emp> customeList){
        List<String> names = customeList.stream().
                map(fName-> fName.getFirstName()).collect(Collectors.toList());

        Set<String> duplicates = names.stream()
                .filter(nm-> Collections.frequency(names, nm)>1)
                .collect(Collectors.toSet());
        System.out.println("Frequency: "+ duplicates);

    }

    static void byDistict(List<Emp> customeList){
        List<String> names = customeList.stream().
                map(fName-> fName.getFirstName()).collect(Collectors.toList());

        List<String> distinctCars = names.stream().distinct().collect(Collectors.toList());
        distinctCars.forEach(System.out::println);
    }

    static void parellelStream(List<Emp> customeList){
        Set<Add> flate = customeList.stream()
                .flatMap(e -> e.getAddressList().parallelStream()).collect(Collectors.toSet());
        System.out.println("*********Flatmap*********"+ flate);

    }
}
