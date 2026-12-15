/* Binary Subarrays With Sum : Given a binary array nums and an integer goal, return the number of non-empty subarrays with a sum goal.
A subarray is a contiguous part of the array.
Example 1:

Input: nums = [1,0,1,0,1], goal = 2
Output: 4
Explanation: The 4 subarrays are bolded and underlined below:
[1,0,1,0,1]
[1,0,1,0,1]
[1,0,1,0,1]
[1,0,1,0,1]
*/
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        if(goal < 0) return 0;
        return helper(nums, goal) - helper(nums,goal-1);
    }
  
    public int helper(int[] nums, int goal){
        if(goal < 0) return 0;
        int i=0, j=0;
        int totalCount = 0;
        int sum = 0;
      
        while(j < nums.length){
            sum += nums[j];
            while(sum > goal){
                sum -= nums[i];
                i++;
            }
            totalCount += j-i+1;
            j++;
        }
      
        return totalCount;
    }
}
