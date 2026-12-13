class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int len = nums1.length;
        int res = 0;
        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<len; i++) {
            for(int j=0; j<len; j++) {
                int sum = nums1[i]+nums2[j];
                map.put(sum,map.getOrDefault(sum,0)+1);
            }
        }

        Arrays.sort(nums3);
        Arrays.sort(nums4);

        for(int i=0; i<len;) {
            int temp = nums3[i];
            int cnt1 = 0;

            do {
                cnt1++;
                i++;
            } while(i<len && nums3[i] == nums3[i-1]);

            for(int j=0; j<len;) {
                int sum = -(temp+nums4[j]);
                int val = map.getOrDefault(sum,0);
                
                if(val != 0) {
                    int cnt2 = 0;

                    do {
                        cnt2++;
                        j++;
                    } while(j<len && nums4[j] == nums4[j-1]);

                    res += (cnt1*cnt2*val);
                } else j++;
            }
        }

        return res;
    }
}