class Solution {
    public int[] runningSum(int[] nums) {
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i]+nums[i-1];
        }
        return nums;
    }
}//no extra space 
//[1,2,3,4] i=1 nums[i]=2,nums[i]=nums[i]+nums[i-1]=1+2=3 like this
