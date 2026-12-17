class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int[] max = new int[nums.length];
        int[] min = new int[nums.length];

        max[0] = nums[0];
        min[0] = nums[0];

        for(int i=1; i<nums.length; i++) {
            if(nums[i] < 0) {
                min[i] = Math.min(nums[i],nums[i]*max[i-1]);
                max[i] = Math.max(nums[i],nums[i]*min[i-1]);
            } else {
                min[i] = Math.min(nums[i],nums[i]*min[i-1]);
                max[i] = Math.max(nums[i],nums[i]*max[i-1]);
            }

            res = Math.max(res,max[i]);
        }

        return res;
    }
}