class Solution {
    public int removeDuplicates(int[] nums)
     {
        int count=0; 
        for(int i=0;i<nums.length;i++)
        {
            if(i<nums.length-1 && nums[i]==nums[i+1])// here it checks present index and next index if same continue if differs add it to count
            {
                continue;
            }
            else
            {
            nums[count]=nums[i];
            count++;
            }
        }
        return count;
    }
}