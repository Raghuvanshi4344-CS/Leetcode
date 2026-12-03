class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l=0,r=0,s=0;
        int max=Integer.MIN_VALUE;
        while(r<nums.length){
            s+=nums[r];
            if(r-l+1==k){
                max=Math.max(s,max);
                s-=nums[l];
                l++;
            }
            r++;
        }
        return (double)max/k;
    }
}