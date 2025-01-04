package Prepration.codepractise.streamsapi;

public class Add {
    String name;
    String city;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Add{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
