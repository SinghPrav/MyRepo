package Prepration.codepractise.array;

public class LargestMountain {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 7, 3, 2, 5};
       int val = longestMountain(arr);
        System.out.println(val);
    }
    public static int longestMountain(int[] arr) {
        int n = arr.length;
        // A mountain must have at least 3 elements.
        if (n < 3) {
            return 0;
        }

        int maxLength = 0;
        int i = 1; // Start checking potential peaks from index 1

        while (i < n - 1) {

            // 1. Check for a PEAK: arr[i] must be strictly greater than both its neighbors.
            if (arr[i - 1] < arr[i] && arr[i] > arr[i + 1]) {

                // arr[i] is a peak, now expand outwards to find the full mountain.

                // 2. EXPAND LEFT (Upward Slope)
                int left = i - 1;
                while (left > 0 && arr[left - 1] < arr[left]) {
                    left--;
                }

                // 3. EXPAND RIGHT (Downward Slope)
                int right = i + 1;
                while (right < n - 1 && arr[right] > arr[right + 1]) {
                    right++;
                }

                // 4. CALCULATE Length
                // The peak is at 'i', the start is 'left', and the end is 'right'.
                int currentLength = right - left + 1;

                // 5. UPDATE Maximum
                maxLength = Math.max(maxLength, currentLength);

                // Optimization: Skip all elements within the current mountain's right slope.
                // The next potential peak must be at least at index 'right'.
                i = right;

            } else {
                // If arr[i] is not a peak, or is part of a non-strict slope (e.g., [1, 2, 2, 3]),
                // simply move to the next element.
                i++;
            }
        }

        return maxLength;
    }
}
