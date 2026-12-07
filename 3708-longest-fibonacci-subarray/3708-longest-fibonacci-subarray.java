class Solution {
    public int longestSubarray(int[] nums) {
        int curr=2;
        int max=2;
        for(int i=2;i<nums.length;i++){
            if(nums[i]==nums[i-1]+nums[i-2]){
                curr++;
                max=Math.max(max,curr);
            }else{
                curr=2;
            }
        

        }
        return max;
        
    }
}