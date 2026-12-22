class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet <Character> seen = new HashSet<>();
        int n=s.length();
        int left=0;
    int max=0;
        for(int right=0;right<n;right++)
        {
            while(seen.contains(s.charAt(right))){
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(right));
            max=Math.max(max,right-left+1);

        }
        return max;
    }
}