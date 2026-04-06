class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;

        if(n == 0)
            return 0;
        if(n==1)
            return 1;
        Set<Integer>st = new TreeSet<>();

        for(int i=0;i<n;i++){
            st.add(nums[i]);
        }

        Iterator<Integer>it = st.iterator();
        int prev = 0;
        if(it.hasNext())
            prev = it.next();

        int len = 1;
        int maxLen = 1;
        while(it.hasNext()){
            int curr = it.next();

            if(curr-prev == 1)
            {
                len++;
                maxLen = Math.max(len,maxLen);
            } else
                len = 1;
            prev = curr;
        }

        return maxLen;

        
    }
}
