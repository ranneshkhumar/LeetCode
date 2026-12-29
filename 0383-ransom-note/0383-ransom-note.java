class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        // Quick optimization: if magazine has fewer letters, it's impossible
        if (ransomNote.length() > magazine.length()) {
            return false;
        }

      
        int[] count = new int[26];

      
        for (char c : magazine.toCharArray()) {
            count[c - 'a']++;
        }

        
        for (char c : ransomNote.toCharArray()) {
            count[c - 'a']--;
         
            if (count[c - 'a'] < 0) {
                return false;
            }
        }

        return true;
    }
}
