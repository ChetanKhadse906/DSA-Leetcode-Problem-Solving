class Solution
{
    public int maxArea(int[] height) 
    {
        int l=0, r=height.length-1, max=Integer.MIN_VALUE;

        while(l <= r)
        {
            int min=Math.min(height[l], height[r]);

            int mostWater=min * (r-l);

            if(height[l] <= height[r])
            {
                l++;
            }
            else
            {
                r--;
            }

            max=Math.max(mostWater, max);
        }

        return max;
    }
}