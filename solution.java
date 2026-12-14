class Solution {
    public String longestPalindrome(String s) {
        if( s==null || s.length()<1)
        {
            return "";
        }
        int so=0;
        int m=0;
        for(int i=0;i<s.length();i++)
        {
            int len1=eac(s,i,i);
            int len2=eac(s,i,i+1);
            int cm=Math.max(len1,len2);
            if(cm > m)
            {
                m=cm;
                so=i-(cm-1)/2;
            }
        }
    return s.substring(so, so+m);
}

private int eac(String s, int l, int r)
{
    while(l >=0 && r<s.length() && s.charAt(l)==s.charAt(r))
    {
        l--;
        r++;
    }
    return r-l-1;
}
}
