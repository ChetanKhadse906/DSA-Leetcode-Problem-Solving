import java.util.*;
class Leetcode1922
{
    int m;
    int n;
    List<int[]> result;

    void dfs(int[][] land, int i, int j, int[] r2, int[] c2)
    {
        land[i][j]=0;

        r2[0]=Math.max(r2[0], i);
        c2[0]=Math.max(c2[0], j);

        // Right
        if(j+1<n && land[i][j+1]==1)
        {
            dfs(land, i, j+1, r2, c2);
        }

        // Left
        if(j-1>=0 && land[i][j-1]==1)
        {
            dfs(land, i, j-1, r2, c2);
        }

        // Down
        if(i+1<m && land[i+1][j]==1)
        {
            dfs(land, i+1, j, r2, c2);
        }

        // Up
        if(i-1>=0 && land[i-1][j]==1)
        {
            dfs(land, i-1,j, r2, c2);
        }

    }

    public int[][] findFarmland(int[][] land) 
    {
        m=land.length;
        n=land[0].length;

        result=new ArrayList<>();

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(land[i][j] == 1)
                {
                    int r1=i;
                    int c1=j;

                    int[] r2={-1}; 
                    int[] c2={-1};

                    dfs(land, i,j,r2, c2);

                    result.add(new int[]{r1, c1, r2[0], c2[0]});

                }
            }
        }

        int[][] resArray=new int[result.size()][4];

        for(int i=0;i<result.size();i++)
        {
            resArray[i]=result.get(i);
        }

        return resArray;
    }
}