/*
 * @lc app=leetcode id=26 lang=java
 *
 * [26] Remove Duplicates from Sorted Array
 *
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/
 *
 * algorithms
 * Easy (64.20%)
 * Likes:    20203
 * Dislikes: 20737
 * Total Accepted:    8.9M
 * Total Submissions: 13.8M
 * Testcase Example:  '[1,1,2]'
 *
 * You are given an integer array nums sorted in non-decreasing order. Let k be
 * the number of distinct elements in nums.
 * 
 * Your task is to:
 * 
 * 
 * Modify nums in-place so that its first k elements contain each distinct
 * value exactly once, in sorted order.
 * Return k.
 * 
 * 
 * Only the first k elements of nums are checked. The remaining elements can
 * have any value, and you do not need to change the length of the array.
 * 
 * Custom Judge:
 * 
 * The judge will test your solution with the following code:
 * 
 * 
 * int[] nums = [...]; // Input array
 * int[] expectedNums = [...]; // The expected answer with correct length
 * 
 * int k = removeDuplicates(nums); // Calls your implementation
 * 
 * assert k == expectedNums.length;
 * for (int i = 0; i < k; i++) {
 * ⁠   assert nums[i] == expectedNums[i];
 * }
 * 
 * 
 * If all assertions pass, then your solution will be accepted.
 * 
 * 
 * Example 1:
 * 
 * 
 * Input: nums = [1,1,2]
 * Output: 2, nums = [1,2,_]
 * Explanation: Your function should return k = 2, with the first two elements
 * of nums being 1 and 2 respectively.
 * It does not matter what you leave beyond the returned k (hence they are
 * underscores).
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: nums = [0,0,1,1,1,2,2,3,3,4]
 * Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
 * Explanation: Your function should return k = 5, with the first five elements
 * of nums being 0, 1, 2, 3, and 4 respectively.
 * It does not matter what you leave beyond the returned k (hence they are
 * underscores).
 * 
 * 
 * 
 * Constraints:
 * 
 * 
 * 1 <= nums.length <= 3 * 10^4
 * -100 <= nums[i] <= 100
 * nums is sorted in non-decreasing order.
 * 
 * 
 */

// @lc code=start
class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0, r = 1;
        while (r < nums.length) {
            if (nums[r] != nums[l]) {
                nums[l + 1] = nums[r];
                l++;
            }
            r++;
        }
        // 1 1 2 2 2 3
        // l r
        // 1 2 2 2 2 3
        // l r
        return l + 1;
    }
}
// @lc code=end
