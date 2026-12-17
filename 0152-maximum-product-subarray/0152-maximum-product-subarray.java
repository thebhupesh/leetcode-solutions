class Solution {
    public int maxProduct(int[] nums) {
        int res = nums[0];
        int prevMin = nums[0];
        int prevMax = nums[0];

        for(int i=1; i<nums.length; i++) {
            int min = prevMin;
            int max = prevMax;

            if(nums[i] < 0) {
                prevMin = Math.min(nums[i],nums[i]*max);
                prevMax = Math.max(nums[i],nums[i]*min);
            } else {
                prevMin = Math.min(nums[i],nums[i]*min);
                prevMax = Math.max(nums[i],nums[i]*max);
            }

            res = Math.max(res,prevMax);
        }

        return res;
    }
}