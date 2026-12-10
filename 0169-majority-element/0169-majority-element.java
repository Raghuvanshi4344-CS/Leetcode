class Solution {
    public int majorityElement(int[] nums) {
        int c=1;
        int x=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]==x) c++;
            else if(c==0) {
                c++;
                x=nums[i];
            }
            else c--;
        }
        return x;
    }
}