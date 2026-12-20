class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int total = n;

        for(int i=0; i<n; i++) {
            sum += nums[i];
            total += i;
        }

        return total-sum;
    }
}