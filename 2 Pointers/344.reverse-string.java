/*
 * @lc app=leetcode id=344 lang=java
 *
 * [344] Reverse String
 */

// @lc code=start
class Solution {
    public void reverseString(char[] s) {
        int l=0, r=s.length-1;
        while (l<r) {
            char temp = s[r];
            s[r] = s[l];
            s[l] = temp;
            l++;r--;
        }
    }
}
// @lc code=end

