package Prepration.codepractise.streamsapi;

import java.util.List;
import java.util.Objects;

class Emp {
    public int getId() {
        return id;
    }

    private int id;
    private String firstName;
    private String lastName;
    private int salary;
    private int depId;
    private List<Add> addList;

    public Emp(int id, String firstName, String lastName, int salary, int depId, List<Add> addList) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.depId = depId;
        this.addList = addList;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Emp emp = (Emp) o;
        return id == emp.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getDepId() {
        return depId;
    }

    public void setDepId(int depId) {
        this.depId = depId;
    }

    public List<Add> getAddressList() {
        return addList;
    }

    public void setAddressList(List<Add> addList) {
        this.addList = addList;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", salary=" + salary +
                ", depId=" + depId +
                ", addList=" + addList +
                '}';
    }
}
