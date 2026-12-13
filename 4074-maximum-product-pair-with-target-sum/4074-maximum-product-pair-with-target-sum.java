class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) map.put(nums[i],i);

        int maxPdt = Integer.MIN_VALUE;
        int[] res = {-1,-1};

        for(int i=0; i<nums.length; i++) {
            int n = target-nums[i];
            Integer idx = map.get(n);
            int pdt = nums[i]*n;

            if(nums[i] != n && idx != null && pdt > maxPdt) {
                if(n>nums[i]) {
                    res[0] = idx;
                    res[1] = i;
                } else {
                    res[0] = i;
                    res[1] = idx;
                }

                maxPdt = pdt;
            }
        }

        return res;
    }
}