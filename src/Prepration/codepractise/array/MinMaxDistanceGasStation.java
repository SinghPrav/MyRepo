package Prepration.codepractise.array;

import java.util.PriorityQueue;

public class MinMaxDistanceGasStation {
    /* Placed gas station of K size so that Max distance will be reduced;

    * */
    public static void main(String[] args) {
        int a[] ={1,13,17,23};
        int k = 4;
        double ans = minimiseMaxDistance(a, k);
        System.out.println("The answer is: " + ans);
    }
    static double minimiseMaxDistance(int a[], int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((d1,d2)-> Double.compare(d1.first,d2.first));
        int n = a.length;
        int howMany[] = new int[n-1];
        for (int i = 0; i < n-1; i++) {
            pq.add(new Pair((a[i+1]-a[i]), i));
        }
        for (int gasStation = 1; gasStation <= k; gasStation++) {
            Pair pair = pq.poll();
            int sectionIdx = pair.second;
            howMany[sectionIdx]++;
            double diff = a[sectionIdx+1]-a[sectionIdx];
            double newLen = diff/(double) (howMany[sectionIdx]+1);
            pq.add(new Pair(newLen, sectionIdx));
        }
        return pq.peek().first;
    }

    static class Pair{
        double first;
        int second;
        Pair(double first, int second) {
            this.first = first;
            this.second = second;
        }
    }
}
