class Solution 
{
    public int waysToSplitArray(int[] nums) 
    {
        int n=nums.length;

        long[] Prefix=new long[n];
        long[] Suffix=new long[n];

        Prefix[0]=nums[0];

        for(int i=1;i<n;i++)
        {
            Prefix[i]=Prefix[i-1]+nums[i];
        }

        Suffix[n-1]=nums[n-1];

        for(int i=n-2;i>=0;i--)
        {
            Suffix[i]=Suffix[i+1]+nums[i];
        } 

        // main logic
        int count=0;

        for(int i=0;i<n-1;i++)
        {
            if(Prefix[i]>=Suffix[i+1])
            {
                count++;
            }
        } 

        return count;  
    }
}