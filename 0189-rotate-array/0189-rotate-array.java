class Solution {
    private void rotateArr(int[] nums, int ptr1, int ptr2) {
        while(ptr1 < ptr2) {
            int temp = nums[ptr1];
            nums[ptr1] = nums[ptr2];
            nums[ptr2] = temp;

            ptr1++;
            ptr2--;
        }
    }

    public void rotate(int[] nums, int k) {
        int len = nums.length;
        k %= len;

        rotateArr(nums,len-k,len-1);
        rotateArr(nums,0,len-k-1);
        rotateArr(nums,0,len-1);
    }
}