class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            freq.put(nums[i],freq.getOrDefault(nums[i],0)+1);
        }
        int n= nums.length;
        for(int i=1;i<=n;i++){
            if(freq.getOrDefault(i, 0)>1){
                ans.add(i);
            }
        }
        return ans;
    }
}