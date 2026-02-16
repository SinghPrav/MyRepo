package Prepration.codepractise.array;
// Find the maximum area of water container
public class WaterContainer {
    public static void main(String[] args) {
        int []heights= {1,8,6,2,5,4,8,3,7};
       System.out.println("OUTPUT Optimise->"+ maxArea(heights));
       System.out.println("OUTPUT Brute->"+ maxAreaBrute(heights));
    }

    //O(N)
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int currentArea = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, currentArea);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    //O(N^2)
    public static int maxAreaBrute(int[] height) {
       // int []heights= {1,8,6,2,5,4,8,3,7};
        int maxArea = 0;

        for (int i = 0; i < height.length; i++) {

            for (int j = i+1; j < height.length; j++) {
                maxArea = Math.max(maxArea, Math.min(height[i], height[j]) * (j-i));
            }
        }

        return maxArea;
    }
}
