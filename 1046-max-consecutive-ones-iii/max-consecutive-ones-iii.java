class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int count=0;
        int maxi=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0) count++;
            while(count>k){
                if(nums[left]==1){
                    left++;
                }else{
                    count--;
                    left++;
                }
            }
            maxi=Math.max(maxi,right-left+1);
        }
        return maxi;
    }
}