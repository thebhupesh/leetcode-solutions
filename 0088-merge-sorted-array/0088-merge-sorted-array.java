class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int pos = m+n-1;
        int ptr1 = m-1;
        int ptr2 = n-1;

        while(ptr1 >= 0 || ptr2 >= 0) {
            if(ptr1 == -1) nums1[pos] = nums2[ptr2--];
            else if(ptr2 == -1) nums1[pos] = nums1[ptr1--];
            else {
                if(nums1[ptr1] >= nums2[ptr2]) nums1[pos] = nums1[ptr1--];
                else nums1[pos] = nums2[ptr2--];
            }

            pos--;
        }
    }
}