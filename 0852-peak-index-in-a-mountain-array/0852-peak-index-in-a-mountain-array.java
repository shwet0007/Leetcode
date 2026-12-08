class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        // for(int i=1;i<nums.length-1;i++){
        //     if(nums[i]>nums[i-1] && nums[i]>nums[i+1]){
        //         return i;
        //     }
        // }
        // return -1;
        int i=0;
        int j= nums.length-1;
        int ans=-1;
        while(i<=j){
            int mid = (j+i)/2;
            if(nums[mid]>=nums[mid+1]){
                 ans=mid;
                 j = mid -1;
            }else if(nums[mid]<nums[mid+1]){
                i = mid + 1;
            }
        }
        return ans;
    }
}