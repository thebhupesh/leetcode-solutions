class Solution {
    public void sortColors(int[] nums) {
        int len = nums.length;
        int cnt0 = 0;
        int cnt2 = 0;

        for(int i=0; i<len; i++) {
            if(nums[i] == 0) cnt0++;
            else if(nums[i] == 2) cnt2++;
            
            nums[i] = 1;
        }

        while(cnt0 > 0 || cnt2 > 0) {
            if(cnt0 > 0) nums[--cnt0] = 0;
            else if(cnt2 > 0) nums[len-(cnt2--)] = 2;
        }
    }
}