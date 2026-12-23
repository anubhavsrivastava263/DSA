class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        int maxLen=0;
        HashSet<Character> CharSet= new HashSet<>();

        for(int right=0;right<s.length();right++){
            while(CharSet.contains(s.charAt(right))){
                CharSet.remove(s.charAt(left));
                left++;
            }
            CharSet.add(s.charAt(right));
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    
        

        
    }
}