class Solution {
    public int[] singleNumber(int[] nums) {
        LinkedHashSet<Integer>set=new LinkedHashSet<>();
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            if(set.contains(nums[i]))
            {
                set.remove(nums[i]);
            }
            else{
                set.add(nums[i]);
            }
        }
        int[] arr = new int[set.size()];
        int i = 0;
for (int num : set) {
    arr[i++] = num;
}
return arr;
    }
}