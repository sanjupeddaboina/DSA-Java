/* Minimum Window Substring : 
Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in 
t (including duplicates) is included in the window. If there is no such substring, return the empty string "". The testcases will be generated such that the answer is unique.

Example 1:
Input: s = "ADOBECODEBANC", t = "ABC"
Output: "BANC"
Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C' from string t.
*/

class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()) return "";

        int[] freq = new int[256];
        int i = 0, j = 0;
        int minLen = Integer.MAX_VALUE;
        int count = 0;
        int startIdx = -1;
        
        for(char c : t.toCharArray()){
            freq[c] ++;
        }

        while(j < s.length()){
            char ch = s.charAt(j);

            if(freq[ch] > 0){
                count ++;
            }
            freq[ch] --;

            while(count == t.length()){
                int currLen = j - i + 1;

                if(currLen < minLen){
                    minLen = currLen;
                    startIdx = i;
                }

                char leftChar = s.charAt(i);
                freq[leftChar] ++;
                if(freq[leftChar] > 0){
                    count --;
                }

                i++;
            }

            j++;
        }

        return (startIdx == -1) ? "" : s.substring(startIdx, startIdx + minLen);
    }
}
