/* No.of substrings containing all 3 characters :
Given a string s consisting only of characters a, b and c.
Return the number of substrings containing at least one occurrence of all these characters a, b and c.
Example 1:

Input: s = "abcabc"
Output: 10
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc", "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again). 
*/

class Solution {
    public int numberOfSubstrings(String s) {
        int totalCount = 0;
        int[] lastSeen = new int[3];
        Arrays.fill(lastSeen,-1);
        
        for(int i=0; i<s.length(); i++){
            lastSeen[s.charAt(i)-'a'] = i;
            if(lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1){
                totalCount += 1 + Math.min(lastSeen[0],Math.min(lastSeen[1],lastSeen[2]));
            }
        }
        return totalCount;
    }
}
