class Solution 
{
    public int secondHighest(String s) 
    {
        List<Integer> list=new ArrayList<>();

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(ch>='0' && ch<='9')
            {
                int digit=(int)ch-48;
                list.add(digit);
            }

        }   

        int largest=-1;
        int second=-1;

        for(int i=0;i<list.size();i++)
        {
            if(list.get(i)>largest)
            {
                second=largest;
                largest=list.get(i);
            }

            if(list.get(i)>second && list.get(i)!=largest)
            {
                second=list.get(i);
            }
        }

        return second;
    }
}