class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int len = nums.length;
        List<Integer> res = new ArrayList<>();

        for(int i=0; i<len; i++) {
            int pos = Math.abs(nums[i]);
            if(nums[pos-1] > 0) nums[pos-1] = -nums[pos-1];
        }

        for(int i=0; i<len; i++) {
            if(nums[i] > 0) res.add(i+1);
        }
        
        return res;
    }
}