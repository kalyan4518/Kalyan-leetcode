class Solution {
    public int[] findOrder(int n, int[][] pre) {
      Map<Integer,List<Integer>> g=new HashMap<>();
      for(int i=0;i<n;i++)
      {
        g.put(i,new ArrayList<>());
      }  
      int[] in=new int[n];
      for(int[] e:pre)
      {
        int u=e[1],v=e[0];
        g.get(u).add(v);
        in[v]++;
      }
      Queue<Integer> q=new LinkedList<>();
      Set<Integer> vis=new HashSet<>();
      for(int i=0;i<n;i++)
      {
        if(in[i]==0)
        {
            q.add(i);
            vis.add(i);
        }
      }
     List<Integer> a=new ArrayList<>();
      while(!q.isEmpty())
      {
        int u=q.remove();
        a.add(u);
        for(int v:g.get(u))
        {
            if(!vis.contains(v))
            {
                in[v]--;
                if(in[v]==0)
                {
                    q.add(v);
                    vis.add(v);
                }
            }
        }
      }
      int[] ans=new int[a.size()];
      for(int i=0;i<ans.length;i++)
      {
        ans[i]=a.get(i);
      }
      if(a.size()==n)
      {
        return ans;
      }
      return new int[]{};
    }
}