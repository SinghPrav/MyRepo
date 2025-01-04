package Prepration.codepractise.array;

import java.util.HashMap;
import java.util.Map;

public class FindUnionInterSection {
    public static void main(String[] args) {
        int a[] = new int[]{1, 2, 3, 4, 5};
        int b[] = new int[]{1, 2, 3};
      //  System.out.println("Size: " + findUnion(a, b));
      //  System.out.println("Size: " + findIntersection(a, b));

        int x[] = new int[]{1, 5, 10, 20, 40, 80};
        int y[] = new int[]{6, 7, 20, 80, 100};
        int z[] = new int[]{3, 4, 15, 20, 30, 70, 80, 120};
        common(x,y,z);
    }
    public static void common(int a[], int b[], int c[]){
        int i=0, j=0, k=0;
        while (i< a.length && j<b.length && k< c.length){
            if(a[i] == b[j] && b[j]==c[k]){
                System.out.println("Common: "+ a[i]);
                i++;
                j++;
                k++;
                while (i < a.length && a[i] == a[i - 1])
                    i++;

                // Skip duplicate elements in BTest[]
                while (j < b.length && b[j] == b[j - 1])
                    j++;

                // Skip duplicate elements in CTest[]
                while (k < c.length && c[k] == c[k - 1])
                    k++;
            }else if(a[i] < b[j]) {
                i++;
            }else if(b[j] < c[k]) {
                j++;
            }
            else {
                k++;
            }
        }
    }

    public static int findUnion(int a[], int b[]) {
        // Your code here
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            map.put(a[i], a[i]);
        }
        for (int j = 0; j < b.length; j++) {
            if (map.get(b[j]) == null) {
                map.put(b[j], b[j]);
            }
        }
        map.entrySet().forEach(it -> {
            System.out.println("Elements: " + it);
        });
        return map.size();
    }

    public static int findIntersection(int a[], int b[]) {
        // Your code here
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            map.put(a[i], a[i]);
        }
        for (int j = 0; j < b.length; j++) {
            if (map.containsKey(b[j])) {
                map.put(b[j], b[j]);
            }
        }
        map.entrySet().forEach(it -> {
            System.out.println("Elements: " + it);
        });
        return map.size();
    }
}
