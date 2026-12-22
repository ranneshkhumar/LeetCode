class Solution {
    public String[] assignUmbrella(int[] rain) {
        int a=0;
        int b=0;

        int n=rain.length;
        String res[]=new String[n];

        for(int i=0;i<n;i++)
        {
            if(rain[i]==0)
            {
                res[i]="None";
            }

            else
            {
                
                if(i<n-1&&rain[i+1]==1)
                {
                    if(a<=b)
                    {
                        a++;
                        res[i]="Alice";
                    }
                    else{
                        b++;
                    res[i]="Bob";
                    }
                }
                else{
                    b++;
                    res[i]="Bob";
                }
            }
        }
        return res;

    }
}