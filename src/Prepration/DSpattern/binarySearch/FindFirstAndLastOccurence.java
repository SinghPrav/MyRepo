package Prepration.DSpattern.binarySearch;

public class FindFirstAndLastOccurence {
    public static void main(String[] args) {
        int a[] = {1, 3, 5, 5, 5, 5, 67, 123, 125};
        int x = 5;
        int first = firstOccurence(a,x);
        int last = lastOccurence(a,x);
        System.out.println("First->"+first+", Last->"+last);
    }
    static int firstOccurence(int a[], int x){
        int low = 0;
        int high = a.length-1;
        int ans = -1;
        while (low<=high) {
            int mid = (high+low)/2;
            if(a[mid] == x) {
                high = mid-1;
                ans = mid;
            }else if(a[mid]<x) {
                low = mid+1;
            }else {
                high = mid-1;
            }
        }
        return ans;
    }
    static int lastOccurence(int a[], int x){
        int low = 0;
        int high = a.length-1;
        int ans = -1;
        while (low<=high) {
            int mid = (high+low)/2;
            if(a[mid] == x) {
                low = mid+1;
                ans = mid;
            }else if(a[mid]<x) {
                low = mid+1;
            }else {
                high = mid-1;
            }
        }
        return ans;
    }
}
