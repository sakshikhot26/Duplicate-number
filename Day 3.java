import java.io.*;
import java.util.*;

 class Solution {
    public int findDuplicate(int[] nums) {
        // Phase 1: Find intersection point within the cycle
        int slow = nums[0];
        int fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Phase 2: Find entry to the cycle, which is the duplicate
        fast = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 3, 4, 2};
        Solution sol = new Solution();
        System.out.println(sol.findDuplicate(arr)); // Output: 3
    }
}
