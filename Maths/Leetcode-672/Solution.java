class Solution 
{
    public int flipLights(int n, int presses) 
    {
        n=Math.min(n, 3);

        if(presses==0)
        {
            return 1;
        }

        if(presses==1)
        {
            int[] nums={2,3,4};

            return nums[n-1];
        }

        if(presses==2)
        {
            int[] nums={2,4,7};

            return nums[n-1];
        } 

        int[] nums={2,4,8};
        return nums[n-1];
    }
}