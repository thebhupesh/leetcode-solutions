class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;

        int[] res = new int[n];

        int pdt1 = 1;
        int pdt2 = 1;

        for(int i=0; i<n; i++) {
            if(i < n/2 || (n%2 != 0 && i == n/2)) {
                res[i] = 1;
                res[n-1-i] = 1;
            }

            res[i] *= pdt1;
            res[n-1-i] *= pdt2;

            pdt1 *= nums[i];
            pdt2 *= nums[n-1-i];
        }

        return res;
    }
}
