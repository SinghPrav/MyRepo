package Prepration.codepractise.streamsapi;

import java.util.List;
import java.util.stream.Collectors;

public class ShortCircuitTeminal {
    public static void main(String[] args) {
        List<Emp> customeList = EmployeeList.employeeGrouping();
        sortCircuit(customeList);
    }
    static void sortCircuit(List<Emp> customeList){
        List<String> names = customeList.stream().
                sorted((e1,e2)-> (int)e2.getSalary()- e1.getSalary())
                .map(nm-> nm.getFirstName()+"->"+nm.getSalary()).collect(Collectors.toList());
        System.out.println("DES Order: "+ names);

       Emp em = customeList.stream().filter(e-> e.getSalary()> 50000).findFirst().get();
        System.out.println("Find First : "+ em);


    }
}
