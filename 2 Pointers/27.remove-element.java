import java.util.Arrays;
import java.util.Objects;
import java.util.function.Supplier;

/*
 * @lc app=leetcode id=27 lang=java
 *
 * [27] Remove Element
 */

// @lc code=start
class Solution {
    public int removeElement(int[] nums, int val) {
        // 3 3 2 2
        // l r
        // 2 3 2 2
        // l r
        if (nums == null)
            return 0;
        int l = 0, r = 0, n = nums.length;
        while (r < n) {
            if (nums[r] != val) {
                nums[l++] = nums[r];
            }
            r++;
        }
        return l;
    }

    private static <T> void test(String name, T expected, Supplier<T> action) {
        T actual = action.get();
        boolean passed = Objects.deepEquals(expected, actual);
        System.out.println((passed ? "PASS " : "FAIL ") + name);
        if (!passed) {
            System.out.println("  expected: " + expected);
            System.out.println("  actual:   " + actual);
        }
    }

    public static void main(String[] args) {
        test("removeElement removes matching values", "2 [2, 2]", () -> {
            int[] nums = { 3, 2, 2, 3 };
            int count = new Solution().removeElement(nums, 3);
            return count + " " + Arrays.toString(Arrays.copyOf(nums, count));
        });

        test("removeElement keeps all values when none match", "3 [1, 2, 3]", () -> {
            int[] nums = { 1, 2, 3 };
            int count = new Solution().removeElement(nums, 4);
            return count + " " + Arrays.toString(Arrays.copyOf(nums, count));
        });

        test("removeElement removes all matching values", "0 []", () -> {
            int[] nums = { 2, 2 };
            int count = new Solution().removeElement(nums, 2);
            return count + " " + Arrays.toString(Arrays.copyOf(nums, count));
        });
    }
}
// @lc code=end
