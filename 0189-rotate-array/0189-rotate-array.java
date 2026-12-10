class Solution {
    void helper(int []arr,int l,int h){
        while(l<h){
            int temp=arr[l];
            arr[l]=arr[h];
            arr[h]=temp;
            l++;
            h--;
        }
    }
    public void rotate(int[] nums, int k) {
        k=k%nums.length-1;
        helper(nums,0,nums.length-1);
        helper(nums,0,k);
        helper(nums,k+1,nums.length-1);
    }
}