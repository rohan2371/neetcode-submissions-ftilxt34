class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int ans[] = new int[2];
        HashMap<Integer,Integer>hmp = new HashMap<>();

        for(int i=0;i<n;i++){
            hmp.put(nums[i],hmp.getOrDefault(nums[i],0) + 1);
        }

        
        for(int i=0;i<n;i++){
            int remaining = target - nums[i];
            if(hmp.containsKey(remaining)){
                // check does we are searching for the remaining and current it is same
                // if it same check wether ele count is more than 1
                if(nums[i] == remaining && hmp.get(nums[i])>1){
                    for(int j=i+1;j<n;j++){
                        if(nums[j] == remaining)
                            {
                                ans[0] = i;
                                ans[1] = j;
                                break;
                            }
                    }
                } else if(nums[i] != remaining){
                    for(int j=i+1;j<n;j++){
                        if(nums[j] == remaining)
                        {
                            ans[0] = i;
                            ans[1] = j;
                            break;
                        }
                    }
                } 
            }   
        }

        return ans;
        
    }
}
