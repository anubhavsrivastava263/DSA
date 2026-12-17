class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int target=0;
        Set<List<Integer>> s=new HashSet<>();
        List<List<Integer>> output=new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
            int sum=nums[i]+nums[j]+nums[k];
            if(sum==target){
                s.add(Arrays.asList(nums[i],nums[j],nums[k]));
                j++;
                k--;
            }
            else if(sum>target){
                k--;
            }
            else j++;
            }
        }
        for(List<Integer> triplets:s){
            output.add(triplets);
        }
        return output;
        
    }
}