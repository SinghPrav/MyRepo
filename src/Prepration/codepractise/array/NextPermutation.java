package Prepration.codepractise.array;

public class NextPermutation {
    public static void main(String[] args) {
    int arr[] = {2, 4, 1, 7, 5, 0};
        //2 4 5 0 1 7
   // int arr[] = {2, 4, 1, 7, 5, 0,9,8};

      //  2 4 1 7 5 8 0 9

      //  int arr[] = {2, 4, 5, 0, 1, 7,9,8};
        // 2 4 5 0 1 8 7 9

   // The next greater permutation of integer.
     int[] res =   nextPermutation(arr);
        for (int ele : res){
            System.out.print( " " + ele);
        }

    }
    public static int[] nextPermutation(int[] arr) {
        int n = arr.length;
        int i = n - 2;
        while (i >= 0 && arr[i] >= arr[i+1]) {
            i--;
        }
        if (i < 0) {
            System.out.print("No next Permutation possible");
            return arr;
        }
        int j = n - 1;
        while (j >= 0 && arr[j] <= arr[i]) {
            j--;
        }
        swap(arr, i, j);
        rev(arr, i+1, n-1);
        return arr;
    }
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private static void rev(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}

