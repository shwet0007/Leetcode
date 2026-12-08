class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] ans = new int[nums.length];

        int i=0;
        int j=nums.length-1;
        int k= ans.length-1;
        while(i<=j && k>=0){
            if(nums[i] * nums[i] > nums[j] * nums[j]){
                ans[k] = nums[i] * nums[i];
                k--;
                i++;
            }else{
                ans[k] = nums[j] * nums[j];
                k--;
                j--;
            }
        }
        return ans;
    }
}