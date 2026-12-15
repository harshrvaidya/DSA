class Solution {
    public void moveZeroes(int[] nums) {
        int index=0;
        for(int i=0;i<nums.length;i++)
        {
           int n=nums[i];
            if(n!=0)
            {
                int t=n;
                n=nums[index];
                nums[index]=t;
                index++;
            }

        }
        while(index!=nums.length)
        {
            nums[index]=0;
            index++;
        }
        
    }
}