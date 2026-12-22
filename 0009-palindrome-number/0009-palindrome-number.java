class Solution {
    public boolean isPalindrome(int x) {
        
        char [] digits=Integer.toString(x).toCharArray();
        System.out.println(digits.length);
        
        int left=0;
        int right=digits.length-1;

        while(left<right)
        {
            if(digits[left]!=digits[right])
            {
                return false;
            }
            else{
                left++;
                right--;
            }
        }
    return true;

    }
}