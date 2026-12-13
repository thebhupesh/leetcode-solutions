class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int len = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        if(len < 4) return res;
        
        Arrays.sort(nums);

        for(int i=0; i<len-3;) {
            if((long)nums[i]+nums[i+1]+nums[i+2]+nums[i+3] > target) break;
            
            for(int j=i+1; j<len-2;) {
                int left = j+1;
                int right = len-1;

                while(left < right) {
                    long val = (long)nums[i]+nums[j]+nums[left]+nums[right];

                    if(val == (long)target) {
                        res.add(new ArrayList<>(List.of(nums[i],nums[j],nums[left],nums[right])));

                        int temp = nums[left];
                        while(left<right && nums[left] == temp) left++;

                        temp = nums[right];
                        while(right > left && nums[right] == temp) right--;
                    } else if(val > (long)target) right--;
                    else left++;
                }

                do {
                    j++;
                } while(j<len-2 && nums[j] == nums[j-1]);
            }

            do {
                i++;
            } while(i<len-3 && nums[i] == nums[i-1]);
        }

        return res;
    }
}