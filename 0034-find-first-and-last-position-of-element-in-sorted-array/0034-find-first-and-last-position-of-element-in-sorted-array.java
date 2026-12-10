class Solution {
    public int first(int []nums,int target){
        int l=0,h=nums.length-1;
        int f=-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[mid]==target){
                f=mid;
                h=mid-1;
            }
            else if(nums[mid]>target) h=mid-1;
            else l=mid+1;
        }
        return f;
    }
    public int last(int []nums,int target){
        int l=0,h=nums.length-1;
        int f=-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(nums[mid]==target){
                f=mid;
                l=mid+1;
            }
            else if(nums[mid]>target) h=mid-1;
            else l=mid+1;
        }
        return f;
    }
    public int[] searchRange(int[] nums, int target) {
        int res[]=new int[2];
        res[0]=first(nums,target);
        res[1]=last(nums,target);
        return res;
    }
}