class Solution {
    public boolean isPalindrome(String s)
     {
        String a=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int f=0;
        int l=a.length()-1;
        boolean ans=true;
        while(f<l)
        {
            if(a.charAt(f)!=a.charAt(l))
            { 
             return false;
             }
            else
            {
                f++;
                l--;
            }
        }
      return ans;
    }
}