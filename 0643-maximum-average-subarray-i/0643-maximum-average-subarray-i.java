class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        int maxAvg=sum;
        for(int i=k;i<nums.length;i++){
            sum=(sum-nums[i-k]+nums[i]);
            maxAvg=Math.max(sum,maxAvg);
        }
     return (double) maxAvg/k;
        
        
    }
}