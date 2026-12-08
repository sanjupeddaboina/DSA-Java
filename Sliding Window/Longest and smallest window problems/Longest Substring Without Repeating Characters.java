/* Longest Substring Without Repeating Characters: 
Given a string s, find the length of the longest substring without duplicate characters.

Example 1:
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
*/

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Set<Character> set = new HashSet<>();

        int i = 0, j = 0;
        int currLen = 0;
        int maxLen = 0;

        while(j < n){
            char ch = s.charAt(j);

            while(i < j && set.contains(ch)){
                set.remove(s.charAt(i));
                i++;
            }

            set.add(ch);

            currLen = j - i + 1;
            maxLen = Math.max(maxLen, currLen);

            j++;
        }

        return maxLen;
    }
}
