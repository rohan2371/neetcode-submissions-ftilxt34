class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;

        Set<Integer>st = new HashSet<>();
        for(int i=0;i<n;i++){
            st.add(nums[i]);
        }

        int maxLen = 0;
        for(int i=0;i<n;i++){
            // start of the sequence 
            if(!st.contains(nums[i]-1)){
                int len = 0;
                while(st.contains(nums[i]+len))
                {
                    len++;
                }
                maxLen = Math.max(maxLen,len);
            }
        }

        return maxLen;
    }
}
