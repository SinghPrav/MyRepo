package Prepration.codepractise.streamsapi;

import java.util.ArrayList;
import java.util.List;

public class EmployeeList {
    public static List<Emp> employeeGrouping() {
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
        customeList.add(new Emp(6, "First", "Duplicate", 80000, 105, addList));
        return customeList;
    }
}
