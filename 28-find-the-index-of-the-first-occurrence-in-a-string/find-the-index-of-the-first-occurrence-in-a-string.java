class Solution 
{
    public int strStr(String haystack, String needle)
     {
        for(int i=0;i<haystack.length()-needle.length()+1;i++) //looping till where we can find the substing 
        {
            if(haystack.charAt(i)==needle.charAt(0)) //checks at the index 0
            {
                if(haystack.substring(i,needle.length()+i).equals(needle)) //checks the substring length is equals to the actual needle length 
                {
                    return i;
                }
            }
        }
        return -1;
    }
}