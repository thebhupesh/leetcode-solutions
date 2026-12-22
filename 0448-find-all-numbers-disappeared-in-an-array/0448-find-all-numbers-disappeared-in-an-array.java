class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int len = nums.length;
        List<Integer> res = new ArrayList<>();

        for(int i=0; i<len; i++) res.add(i+1);

        for(int i=0; i<len; i++) {
            if(res.get(nums[i]-1) != -1) res.set(nums[i]-1,-1);
        }

        int pos = 0;
        while(pos < res.size()) {
            if(res.get(pos) == -1) res.remove(pos);
            else pos++;
        }

        return res;
    }
}