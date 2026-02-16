package Prepration.codepractise.array;

import java.util.ArrayList;
import java.util.List;

// Find the majority element which is more than n/2 and n/3 times in array
public class MajorityElementsNBy2and3 {
    public static void main(String[] args) {
        int[] nums = {3,2,3};
        System.out.println("Majority element by moore's voting algorithm: "+ majorityElement(nums));
        /*
            Pseudocode for finding majority element (> n/2 times) using Moore's Voting Algorithm:
            1. Initialize count = 0, candidate = None
            2. For each number in array:
                a. If count == 0, set candidate = number
                b. If number == candidate, increment count
                c. Else, decrement count
            3. (Optional) Verify candidate appears more than n/2 times
        */
        int[] a = {1,1,1,2,3,3,3};
        System.out.println("Majority element floor of n/3 by moore's voting algorithm: "+ majorityElementByFloor3(a));
    }

    public static int majorityElement(int[] nums) {
        // Moore's Voting Algorithm
        int count = 0;
        int element = 0;
        for (int num : nums) {
            if (count == 0) {
                element = num;
            }
            count += (num == element) ? 1 : -1;
        }
        // Optional: Verify element is actually the majority
        count = 0;
        for (int num : nums) {
            if (num == element) count++;
        }
        return count > nums.length / 2 ? element : -1;
    }

    // For finding majority element floor(N/3) times, we can have at most 2 elements
    // we can use a modified version of Moore's Voting Algorithm
    public static List<Integer> majorityElementByFloor3(int[] nums) {
        int count1 = 0, count2 = 0, element1 = 0, element2 = 0;
        for (int num : nums) {
            if (count1 == 0 && num != element2) {
                count1++;
                element1 = num;
            } else if (count2 ==0 && element1 != num) {
                count2++;
                element2 = num;
            } else if (element1 == num) {
                count1 ++;
            } else if (element2 == num) {
                count2++;
            } else {
                count1--;
                count2--;
            }
        }
        List<Integer> result = new ArrayList<>();
        count1 = count2 = 0;
        for (int num : nums) {
            if (num == element1) count1++;
            else if (num == element2) count2++;
        }
        int n = nums.length;
        if (count1 > n / 3) result.add(element1);
        if (count2 > n / 3) result.add(element2);
        return result;
    }
}
