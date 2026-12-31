class Solution 
{
    public int pivotIndex(int[] nums) 
    {
        int n=nums.length;

        int Prefix[]=new int[n];
        int Suffix[]=new int[n];

        int leftSum=0;
        int rightSum=0;

        for(int i=0;i<n;i++)
        {
            leftSum+=nums[i];
            Prefix[i]=leftSum;

            rightSum+=nums[n-1-i];
            Suffix[n-1-i]=rightSum;
        }

        // main logic
        for(int i = 0; i < n; i++) 
        {
            int left = (i == 0) ? 0 : Prefix[i-1];

            int right = (i == n-1) ? 0 : Suffix[i+1];

            if(left == right) 
            {
                return i;
            }
        }

        return -1;
    }
}