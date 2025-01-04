package Prepration.codepractise.array;

public class NextPermutation {
    public static void main(String[] args) {
    int arr[] = {2, 4, 1, 7, 5, 0}; //2 4 5 0 1 7
     int[] res =   nextPermutation(arr);
        for (int ele : res){
            System.out.print( " " + ele);
        }

    }
    public static int[] nextPermutation(int[] arr) {
        // Convert the input string to a list of characters
        int n = arr.length;
        int i = n - 2;
        // Find the largest index i such that arr[i] < arr[i+1]
        while (i >= 0 && arr[i] >= arr[i+1]) {
            i--;
        }
        // If no such index exists, return "No next Permutation"
        if (i < 0) {
            System.out.print("No next Permutation possible");
            return arr;
        }
        int j = n - 1;
        // Find the largest index j such that arr[i] < arr[j]
        while (j >= 0 && arr[j] <= arr[i]) {
            j--;
        }
        // Swap arr[i] and arr[j]
        swap(arr, i, j);
        //Reverse the sublist arr[start:end+1]
        rev(arr, i+1, n-1);
        return arr;
    }
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    //Function to reverse the array
    private static void rev(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}

