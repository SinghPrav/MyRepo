package Prepration.JAVA.basic;

import java.util.HashMap;

public class MapTest {
    public static void main(String[] args) {
        ATest a= new ATest(2);
        HashMap<ATest, Integer> map = new HashMap<>();
        for(int i=0;i<5;i++) {
            map.put(a, i);
        }
        System.out.println("Size-> "+map.size());
    }
}
