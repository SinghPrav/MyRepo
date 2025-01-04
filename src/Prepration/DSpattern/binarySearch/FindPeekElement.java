package Prepration.DSpattern.binarySearch;

public class FindPeekElement {
    public static void main(String[] args) {
        /* Check with corner cases of peek and increasing sequence and dec seq
        * */
        //int a[] = {1,2,3,4,5,6,7,8,5,1};
        int a[] = {1,5,2,6,3};
        int peek = findPeek(a);
        System.out.println("PEEK: "+peek);
    }

    private static int findPeek(int[] a) {
        int n= a.length;
        if(n==1) return -1;
        if(a[0]>a[1]) return a[0];
        if(a[n-1]>a[n-2]) return a[n-1];
        int low = 1;
        int high = n-2;
        while(low<=high){
            int mid = (low+high)/2;
            if(a[mid] > a[mid-1] && a[mid] >a[mid+1]) {
                return a[mid];
            }else if(a[mid] > a[mid -1]){
                low = mid+1;
            }else {
                high = mid -1;
            }
        }
        return -1;
    }

}
