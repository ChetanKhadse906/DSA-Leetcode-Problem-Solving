class Solution 
{
    public int maxLevel(int x, int fastRate, int slowRate, int t) 
    {
        while(t!=0)
        {
            if(x>=100)  return x; 
            
            if(x<70)
            {
                if(t>=fastRate)
                {
                    x+=1;
                    t-=fastRate;
                }
                else
                {
                    break;
                }
            }

            if(x>=70)
            {
                if(t>=slowRate)
                {
                    x+=1;
                    t-=slowRate;
                }
                else
                {
                    break;
                }
            }
        }

        return x;
    }
}