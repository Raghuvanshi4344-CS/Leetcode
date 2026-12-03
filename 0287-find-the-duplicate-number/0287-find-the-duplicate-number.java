class Solution {
    public int findDuplicate(int[] nums) {
        int i=0;
        for(;i<nums.length;){
            int ci=nums[i]-1;
            if(nums[i]!=nums[ci]){
                int temp=nums[i];
                nums[i]=nums[ci];
                nums[ci]=temp;
            }
            else i++;
        }
        for(i=0;i<nums.length;i++){
            if(nums[i]-1!=i){
                return nums[i];
            }
        }
        return nums.length;
    }
}