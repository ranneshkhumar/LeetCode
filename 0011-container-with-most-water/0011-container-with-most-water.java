class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int area=0;
        int l=right-left;
        int b=Integer.MIN_VALUE;
        int max=Integer.MIN_VALUE;

        while(left<right)
        {
           l=right-left;                     
            b=Math.min(height[left],height[right]);
            area=l*b;
            max=Math.max(area,max);

            if(height[left]<height[right])
            {
                left++;
                
               

            }
            else if(height[left]>height[right]){
                right--;
              
                
            }
            else{
                left++;
                right--;
                
            }
            
            
        }

        return max;
    }
}