class Solution {

    public int trap(int[] height) {
        List<Integer>maxLeft = new ArrayList<>();
        List<Integer>maxRight = new ArrayList<>();
        int n = height.length;
        maxLeftHeight(height,maxLeft,n);
        maxRightHeight(height,maxRight,n);
        Collections.reverse(maxRight);

        int res = 0;
        for(int i=0;i<n;i++)
        {
            int temp = Math.min(maxLeft.get(i),maxRight.get(i)) - height[i];

            if(temp > 0)
                res+=temp;
        }

        return res;

    }


    public void maxRightHeight(int[] height, List<Integer>maxRight, int n)
    {
        
        int curr_max = 0;
        for(int i=n-1;i>=0;i--)
        {
            if(i== n-1)
            {
                maxRight.add(0);
                curr_max = height[i];
            }
            else {
                maxRight.add(curr_max);
                if(height[i] > curr_max)
                    curr_max = height[i];
            }
        }
    }
    public void maxLeftHeight(int[] height , List<Integer>maxLeft,int n)
    {

       
        int curr_max = 0;
        for(int i=0;i<n;i++)
        {
            if(i==0)
            {
                maxLeft.add(0);
                curr_max = height[i];
            }
                
            else 
            {
                maxLeft.add(curr_max);

                if(height[i] > curr_max)
                    curr_max = height[i];
            }

        }
    }
}