class Solution 
{
    public int minimumAverageDifference(int[] nums) 
    {
        int n=nums.length;

        long Prefix[]=new long[n];
        long Suffix[]=new long[n];

        Prefix[0]=nums[0];

        for(int i=1;i<n;i++)
        {
            Prefix[i]=Prefix[i-1]+(int)nums[i];
        }

        Suffix[n-1]=nums[n-1];

        for(int i=n-2;i>=0;i--)
        {
            Suffix[i]=Suffix[i+1]+(int)nums[i];
        }

        // main loop
        int min=Integer.MAX_VALUE;
        int index=0;

        for(int i=0;i<n;i++)
        {
            long Avg1=Prefix[i]/(i+1);

            long Avg2=0;
            if((n-i-1)==0) 
            {
                Avg2=0;
            }
            else
            {
                Avg2=Suffix[i+1]/(n-i-1);
            }
          
            long diff=Math.abs(Avg1-Avg2);

            if(diff<min)
            {
                min=(int)diff;
                index=i;
            }
        }

        return index;
    }
}