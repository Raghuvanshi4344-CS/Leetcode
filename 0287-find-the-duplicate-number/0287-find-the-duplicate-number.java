class Solution {
    public int findDuplicate(int[] nums) {
        int f=nums[nums[0]];
        int s=nums[0];
        while(f!=s){
            s=nums[s];
            f=nums[nums[f]];
        }
        s=0;
        while(f!=s){
            s=nums[s];
            f=nums[f];
        }
        return s;
    }
}