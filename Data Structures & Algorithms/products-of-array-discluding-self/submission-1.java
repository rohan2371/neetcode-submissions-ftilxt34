class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int product = 1;

        boolean zero_flag = false;
        int zero_count = 0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]!=0)
                 product*=nums[i];
            else 
            {
                zero_flag = true;
                zero_count++;
            }
                

        }
        
        if(zero_count > 1){
            return new int[n];
        }
        for(int i=0;i<n;i++){
            if(zero_flag && nums[i]!=0)
                nums[i] = 0;
            else if(nums[i] == 0)
                nums[i] = product;
            else 
                nums[i] = product/nums[i];
        }

        return nums;
        
    }
}  
