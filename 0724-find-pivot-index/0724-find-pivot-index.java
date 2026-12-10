class Solution {
    public int pivotIndex(int[] nums) {
        int s=0;
        for(int i:nums){
            s+=i;
        }
        int s2=0;
        for(int i=0;i<nums.length;i++){
            s2+=nums[i];
            if(s==s2) return i;
            s-=nums[i];
        }
        return -1;
    }
}