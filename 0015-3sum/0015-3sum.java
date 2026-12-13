class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        int len = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0; i<len-2;) {
            if(nums[i] > 0) break;
            
            int left = i+1;
            int right = len-1;
            int prev = nums[i];

            while(left < right) {
                int val = prev+nums[left]+nums[right];
                if(val == 0) {
                    res.add(new ArrayList<>(List.of(prev,nums[left],nums[right])));

                    int temp = nums[left];
                    while(left < right && nums[left] == temp) left++;
                    
                    temp = nums[right];
                    while(right > left && nums[right] == temp) right--;
                }
                else if(val > 0) right--;
                else left++;
            }

            do {
                i++;
            } while(i < len-2 && nums[i] == prev);
        }

        return res;
    }
}