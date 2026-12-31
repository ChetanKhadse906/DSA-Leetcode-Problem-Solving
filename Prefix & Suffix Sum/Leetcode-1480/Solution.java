// running sum with same array
class Solution 
{
    public int[] runningSum(int[] nums) 
    {
        int n=nums.length;

        for(int i=1;i<n;i++)
        {
            nums[i]=nums[i-1]+nums[i];
        } 

        return nums;
    }
}

// Creating an extra PrefixSum array for running sum
class Solution 
{
    public int[] runningSum(int[] nums) 
    {
        int n=nums.length;
        int Prefix[]=new int[n];

        Prefix[0]=nums[0];

        for(int i=1;i<n;i++)
        {
            Prefix[i]=Prefix[i-1]+nums[i];
        } 

        return Prefix;
    }
}
