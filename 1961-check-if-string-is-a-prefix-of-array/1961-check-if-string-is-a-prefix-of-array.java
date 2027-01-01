class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str=new StringBuilder();
        int n=s.length();
        for(String a:words)
        {
            str.append(a);
            // System.out.println(str);
            if(str.toString().equals(s))
                return true;
        }
        // String s1=str.toString();
        // if(s1.substring(0,n).contains(s))
        //     return true;
        return false;
    }
}