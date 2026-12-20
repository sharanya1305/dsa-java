//Problem: 1480. Running Sum of 1d Array
//Approach: In-place running total
//Time: O(n) | Space: O(1)

class Solution {
    public int[] runningSum(int[] nums) {
        int curr_sum=0;
        for(int i=0;i<nums.length;i++)
        {
            nums[i]=curr_sum+nums[i];
            curr_sum=nums[i];
        }
        return nums;
    }
}

