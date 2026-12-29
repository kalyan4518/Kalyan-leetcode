class Solution {
    public int majorityElement(int[] nums)
     {
        HashMap<Integer,Integer>a=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            a.put(nums[i],a.getOrDefault(nums[i],0)+1);
        }
        int max=0;
        int ans=-1;
        for(int k:a.keySet())
        {
            if(a.get(k)>max)
            {
                max=a.get(k);
                ans=k;
            }
        }
     return ans;
        
    }
}