/*
 * @lc app=leetcode id=905 lang=java
 *
 * [905] Sort Array By Parity
 *
 * https://leetcode.com/problems/sort-array-by-parity/description/
 *
 * algorithms
 * Easy (76.76%)
 * Likes:    5816
 * Dislikes: 162
 * Total Accepted:    1.1M
 * Total Submissions: 1.5M
 * Testcase Example:  '[3,1,2,4]'
 *
 * Given an integer array nums, move all the even integers at the beginning of
 * the array followed by all the odd integers.
 * 
 * Return any array that satisfies this condition.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: nums = [3,1,2,4]
 * Output: [2,4,3,1]
 * Explanation: The outputs [4,2,3,1], [2,4,1,3], and [4,2,1,3] would also be
 * accepted.
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: nums = [0]
 * Output: [0]
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= nums.length <= 5000
 * 0 <= nums[i] <= 5000
 * 
 * 
 */

// @lc code=start
class Solution {
    public int[] sortArrayByParity(int[] nums) {
        if (nums == null)
            return new int[] {};
        int n = nums.length;

        // SAME DIR 2 PTRS - ensures 1st group's order preserved, 2nd wont

        int l = 0, r = 0;
        while (r < n) {
            if (nums[r] % 2 == 0) {
                int temp = nums[l];
                nums[l++] = nums[r];
                nums[r] = temp;
            }
            r++;
        }

        // OPP DIR 2 PTRS

        // int l = 0, r = n - 1;
        // while (l <= r) {
        // if (nums[l] % 2 == 0)
        // l++;
        // else if (nums[r] % 2 != 0)
        // r--;
        // else {
        // int temp = nums[l];
        // nums[l++] = nums[r];
        // nums[r--] = temp;
        // }
        // }
        return nums;
    }
}
// @lc code=end
