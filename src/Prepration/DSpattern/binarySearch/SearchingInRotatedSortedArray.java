package Prepration.DSpattern.binarySearch;



public class SearchingInRotatedSortedArray {
    public static void main(String[] args) {
      //  int a[] = {7, 8, 9, 1, 2, 3, 4, 5, 6};
        int[] a = {7, 8, 1, 2, 3, 3, 3, 4, 5, 6};
        int target = 3;
        int value = findTarget(a, target);
        System.out.println("Output index :->"+value);
    }

    private static int findTarget(int[] a, int target) {
        int low=0;
        int high = a.length-1;
       // for (int i = 0; i < a.length; i++) {
            while (low<=high) {
                int mid = (low+high)/2;
                if(a[mid] == target) {
                    return mid;
                }
                if (a[low] == a[mid] && a[mid] == a[high]) {
                    low = low + 1;
                    high = high - 1;
                    continue;
                }
                if(a[low] <= a[mid] ){
                    if(a[low] <= target && target <= a[mid]){
                        high = mid-1;
                    }else {
                        low = mid+1;
                    }
                }else {
                    if(a[high] >= target && target >= a[mid]) {
                        high = mid-1;
                    }else {
                        low = mid +1;
                    }
                }
            }
      //  }
        return -1;
    }
}
