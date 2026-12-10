class Solution {
    public int search(int[] nums, int n) {
        int l=0,h=nums.length-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[mid]==n){
                return mid;
            }
            if(nums[mid]>=nums[l]){
                if(nums[l]<=n && nums[mid]>n){
                    h=mid-1;
                }
                else l=mid+1;
            }
            else if(nums[mid]<n && nums[h]>=n){
                l=mid+1;
            }
            else h=mid-1;
        }
        return -1;
    }
}