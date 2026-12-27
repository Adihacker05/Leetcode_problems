class Solution {
    public int candy(int[] rat) {
        int l=rat.length;
        int left [] = new int[l];
        int rig [] = new int[l];
        int can=0;
        for(int i=0 ; i<l ;i++)
        {
            if(rat[i]==0)
            {
                left[i]=1;
            }
            else if(i-1<0)
            {
                left[i]=1;
            }
            else if(rat[i-1]<rat[i])
            {
                left[i]=left[i-1]+1;
            }
            else
            {
                left[i]=1;
            }
        }
        for(int i=l-1 ; i>=0 ;i--)
        {
            if(rat[i]==0)
            {
                rig[i]=1;
            }
            else if(i+1>=l)
            {
                rig[i]=1;
            }
            else if(rat[i]>rat[i+1])
            {
                rig[i]=rig[i+1]+1;
            }
            else
            {
                rig[i]=1;
            }
        }
        for(int i=0;i<l;i++)
        {
            can=can+Math.max(left[i],rig[i]);
        }
        return can;
    }
}