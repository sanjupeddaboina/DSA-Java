/* Max Consecutive Ones III : 
Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.
Example 1:

Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
  */

class Solution {
    public int longestOnes(int[] nums, int k) {
        int i = 0, j = 0;
        int max = 0, zeros = 0;

        while(j < nums.length){
            if(nums[j] == 0) zeros++;
            
            if(zeros > k){
                if(nums[i] == 0) zeros--;
                i++;
            }
            if(zeros <= k){
                int len = j-i+1;
                max = Math.max(max,len);
            }
            j++;
        }
        return max;
    }
}
