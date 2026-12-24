class Solution 
{
    public int bulbSwitch(int n) 
    {
        return (int) Math.sqrt(n);       
    }
}


// Binary Search
// TLE

// class Solution 
// {
//     public int bulbSwitch(int n) 
//     {
//         int count=0;

//         for(int i=1;i<=n;i++)
//         {
//             if(isPerfectSq(i))
//             {
//                 count++;
//             }
//         }

//         return count;   
//     }

//     boolean isPerfectSq(int n)
//     {
//         long low=1;
//         long high=n;

//         while(low<=high)
//         {
//             long mid=low+(high-low)/2;

//             long mul=mid*mid;

//             if(mul==n)
//             {
//                 return true;
//             }
//             else if(mul>n)
//             {
//                 high=mid-1;
//             }
//             else
//             {
//                 low=mid+1;
//             }
//         }

//         return false;
//     }
// }