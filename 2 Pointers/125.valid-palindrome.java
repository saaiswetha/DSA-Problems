/*
 * @lc app=leetcode id=125 lang=java
 *
 * [125] Valid Palindrome
 */

// @lc code=start
class Solution {
    public boolean isPalindrome(String s) {
                int n = s.length(), l = 0, r = n - 1;
        while(l<r){
            // skip non alphanumeric
            char left = s.charAt(l), right = s.charAt(r);
            if(!Character.isLetterOrDigit(left)){
                l++;
            } else if(!Character.isLetterOrDigit(right)){
                r--;
            } else { // checking for equality among alphanumeric chars
                if(Character.toLowerCase(left) != Character.toLowerCase(right)){
                    return false;
                }
                l++; r--;
            }
        }
        return true;
    }
}
// @lc code=end

