class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] res = new int[n];
        Arrays.fill(res,1);

        int pdt1 = 1;
        int pdt2 = 1;

        for(int i=0; i<n; i++) {
            res[i] *= pdt1;
            res[n-1-i] *= pdt2;

            pdt1 *= nums[i];
            pdt2 *= nums[n-1-i];
        }

        return res;
    }
}
