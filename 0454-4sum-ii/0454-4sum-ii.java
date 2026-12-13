class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int len = nums1.length;
        int res = 0;
        
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        Arrays.sort(nums3);
        Arrays.sort(nums4);

        for(int i=0; i<len; i++) {            
            for(int j=0; j<len; j++) {
                int ptr1 = 0;
                int ptr2 = len-1;

                while(ptr1 < len && ptr2 >= 0) {
                    long val = (long)nums1[i]+nums2[j]+nums3[ptr1]+nums4[ptr2];

                    if(val == 0) {
                        int temp = nums3[ptr1];
                        int cntPtr1 = 0;
                        int cntPtr2 = 0;

                        while(ptr1 < len && nums3[ptr1] == temp) {
                            ptr1++;
                            cntPtr1++;
                        }
                        
                        temp = nums4[ptr2];
                    
                        while(ptr2 >=0 && nums4[ptr2] == temp) {
                            ptr2--;
                            cntPtr2++;
                        }

                        res += (cntPtr1 * cntPtr2);
                    }
                    else if(val > 0) ptr2--;
                    else ptr1++;
                }
            }
        }

        return res;
    }
}