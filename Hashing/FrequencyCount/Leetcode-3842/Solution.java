class Solution 
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        List<Integer> list=new ArrayList<>();

        int nums[]=new int [101];

        for(int i=0;i<bulbs.size();i++)
        {
            int bulb=bulbs.get(i);

            if(nums[bulb]==0)
            {
                nums[bulb]=1;
            }
            else
            {
                nums[bulb]=0;
            }
        }

        for(int i=0;i<101;i++)
        {
            if(nums[i]==1)
            {
                list.add(i);
            }
        }

        return list;
    }
}


// Using HashMap
class Solution
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        ArrayList<Integer> list=new ArrayList<>();

        int n=bulbs.size();

        HashMap<Integer, Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++)
        {
            mp.put(bulbs.get(i), mp.getOrDefault(bulbs.get(i), 0)+1);
        }

        for(Map.Entry<Integer, Integer> entry: mp.entrySet())
        {
            int key=entry.getKey();
            int value=entry.getValue();

            if(value%2 !=0)
            {
                list.add(key);
            }
        }
        
        Collections.sort(list);

        return list;
    }
}