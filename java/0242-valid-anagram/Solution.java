class Solution {
    public boolean isAnagram(String s, String t) 
    {
        boolean ans=true;
        if(s.length()!=t.length())
        {
            ans=false;
        }
         char a1[]=s.toCharArray();
         char b1[]=t.toCharArray();

         Arrays.sort(a1);
         Arrays.sort(b1);

         s=Arrays.toString(a1);
         t=Arrays.toString(b1);

         if(s.equals(t))
          ans=true;
          else
          ans=false;

          return ans;
    }
}