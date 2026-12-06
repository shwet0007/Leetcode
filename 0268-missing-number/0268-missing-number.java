class Solution {
    public int missingNumber(int[] nums) {
        
        // int n = nums.length;
        // int sum1 = (n*(n+1))/2;
        // int sum2 = 0;
        // for(int i=0;i<nums.length;i++){
        //     sum2 = sum2 + nums[i];
        // }
        // return sum1 - sum2;

        int xorSum =0;
        for(int i=0;i<nums.length;i++){
            xorSum = xorSum ^ nums[i];
        }
        int n = nums.length;
        for(int i=0;i<=n;i++){
             xorSum = xorSum ^ i;
        }
        return xorSum;
    }
}