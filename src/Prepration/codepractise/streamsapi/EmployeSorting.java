package Prepration.codepractise.streamsapi;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class EmployeSorting {
    public static void main(String[] args) {
        List<Emp> customeList = EmployeeList.employeeGrouping();
        sortingOfEmpoyess(customeList);
    }
    static void sortingOfEmpoyess(List<Emp> customeList){

        List<String> names = customeList.stream().
               sorted((e1,e2)-> (int)e2.getSalary()- e1.getSalary())
                .map(nm-> nm.getFirstName()+"->"+nm.getSalary()).collect(Collectors.toList());
        System.out.println("DES Order: "+ names);

        //3rd highest salary
        List<String> thirdHig = customeList.stream().
                sorted((e1,e2)-> (int)e2.getSalary()- e1.getSalary())
                .skip(3)
                .map(nm-> nm.getFirstName()+"->"+nm.getSalary())
                .collect(Collectors.toList());
        System.out.println("Less than 3rd highest salary: "+ thirdHig);

        //Top three highest salary
        List<String> topThree = customeList.stream().
                sorted((e1,e2)-> (int)e2.getSalary()- e1.getSalary())
                .limit(3)
                .map(nm-> nm.getFirstName()+"->"+nm.getSalary())
                .collect(Collectors.toList());
        System.out.println("Top three highest salary: "+ topThree);
    }
}
