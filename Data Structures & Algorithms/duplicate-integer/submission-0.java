
class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        long ele =  Arrays.stream(nums).distinct().count();

        int n = nums.length;

        if(ele == n)
            return false;
        return true;
    }
}