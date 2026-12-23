class Solution {
    public boolean isValid(String s) {

        Stack <Character> stack = new Stack<>();
        int n=s.length();
    if(n==1)
    return false;
        for(int i=0;i<n;i++)
        {
            if(s.charAt(i)=='('||s.charAt(i)=='['||s.charAt(i)=='{')
            {
                stack.push(s.charAt(i));
            }
            else
            {
                if(stack.isEmpty())
                {
                    return false;
                }
                if(!((s.charAt(i)==')'&&stack.pop()=='(')||(s.charAt(i)==']'&&stack.pop()=='[')||(s.charAt(i)=='}'&&stack.pop()=='{')))
                {
                    return false;
                }
            }
        
        }
        if(stack.isEmpty())
            return true;
        else
            return false;

        

        
        
    }
}