class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int sum = nums[0];

        for(int i=1; i<nums.length; i++) {
            sum += nums[i];
            if(nums[i] > sum) sum = nums[i];

            maxSum = Math.max(maxSum,sum);
        }

        return maxSum;
    }
}