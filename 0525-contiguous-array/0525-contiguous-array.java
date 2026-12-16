class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        mp.put(0,-1);
        int sum=0;
        int maxLen=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                sum--;
            }
            else{
                sum++;
            }
            if(mp.containsKey(sum)){
                int len=i-mp.get(sum);
                maxLen=Math.max(len,maxLen);
            }else{
                mp.put(sum,i);
            }
        }
        return maxLen;
    }
}