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

        for(int i=0; i<len; i++) {
            for(int j=0; j<len; j++) {
                int sum = (-1)*(nums3[i]+nums4[j]);
                if(map.containsKey(sum)) res += map.get(sum);
            }
        }

        return res;
    }
}