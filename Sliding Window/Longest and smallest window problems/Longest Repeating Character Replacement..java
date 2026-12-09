/* Longest Repeating Character Replacement : 
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. 
You can perform this operation at most k times. Return the length of the longest substring containing the same letter you can get after performing the above operations.

Example 1:
Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.
*/

class Solution {
    public int characterReplacement(String s, int k) {
        int maxLen = 0;
        int maxFreq = 0;
        int i=0, j=0;
      
        int[] freq = new int[26];
      
        while(j < s.length()){
            int ch = s.charAt(j) - 'A';
            freq[ch]++;
            maxFreq = Math.max(maxFreq,freq[ch]);
          
            while((j-i+1) - maxFreq > k){
                freq[s.charAt(i)-'A']--;
                i++;
            }
          
            int len = j-i+1;
            maxLen = Math.max(maxLen,len);
            j++;
        }
        return maxLen;
    }
}
