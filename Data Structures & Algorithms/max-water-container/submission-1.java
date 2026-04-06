class Solution {
    public int maxArea(int[] heights) {
        
        int n = heights.length;
        int i=0,j=n-1;
        int max_area = Integer.MIN_VALUE;
        while(i<j)
        {
            int height = Math.min(heights[i],heights[j]);
            int length = j - i;
            int area = height * length;
            if(area > max_area)
            {
                max_area = area;
            }

            if(heights[i]<heights[j])
                i++;
            else if(heights[i]> heights[j])
                j--;
            else{
                i++;
                j--;
            }
                
        }
        return max_area;
    }
}
