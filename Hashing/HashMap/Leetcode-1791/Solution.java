class Solution 
{
    public int findCenter(int[][] edges) 
    {
        HashMap<Integer, Integer> mp=new HashMap<>();

        for(int[] edge : edges)
        {
            int u=edge[0];
            int v=edge[1];

            mp.put(u , mp.getOrDefault(u, 0) + 1);
            mp.put(v , mp.getOrDefault(v, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry: mp.entrySet())
        {
            int key=entry.getKey();
            int value=entry.getValue();

            if(value==edges.length)
            {
                return key;
            }
        }    

        return -1;
    }
}