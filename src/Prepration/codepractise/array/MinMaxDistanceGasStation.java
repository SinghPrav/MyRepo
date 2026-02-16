package Prepration.codepractise.array;

import java.util.PriorityQueue;
// let's say we have a road with gas stations at certain positions,
// and we want to add K more gas stations to
// minimize the maximum distance between any two adjacent gas stations.
// We can use a priority queue (max heap)
// to keep track of the largest gaps between existing gas stations
// and iteratively add new gas stations in
// those gaps until we've added all K gas stations.
// After adding K gas stations,
// the maximum distance between adjacent gas stations will be minimized.
public class MinMaxDistanceGasStation {
    /* Placed gas station of K size so that Max distance will be reduced;

    * */
    public static void main(String[] args) {
       // int a[] ={1,13,17,23};
      //  int k = 4;
       // int a[] = {1, 2, 3, 4, 5};
     //   int k = 2;
        int a[] ={ 3, 6, 12, 19, 33};
        int k = 3;
        double ans = minimiseMaxDistance(a, k);
        System.out.println("The answer is: " + ans);
    }
    static double minimiseMaxDistance(int a[], int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((Pair p1, Pair p2) -> Double.compare(p2.value, p1.value));
        int n = a.length;
        int howMany[] = new int[n-1];
        for (int i = 0; i < n-1; i++) {
            pq.add(new Pair((a[i+1]-a[i]), i));
        }
        for (int gasStation = 1; gasStation <= k; gasStation++) {
            Pair pair = pq.poll();
            int sectionIdx = pair.index;
            howMany[sectionIdx]++;
            double diff = pair.value;//a[sectionIdx+1]-a[sectionIdx];
            double newLen = diff/(double) (howMany[sectionIdx]+1);
            pq.add(new Pair(newLen, sectionIdx));
        }
        return pq.peek().value;
    }

    static class Pair{
        double value;
        int index;
        Pair(double first, int second) {
            this.value = first;
            this.index = second;
        }
    }
}
