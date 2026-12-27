class Solution {
    public int candy(int[] rat) {
        int sum=1;
        int i=1;
        int n=rat.length;
        while(i<n)
        {
            if(rat[i]==rat[i-1])
            {
                sum+=1;
                i+=1;
                continue;
            }
            int peak=1;
            while(i<n && rat[i]>rat[i-1])
            {
                peak+=1;
                sum+=peak;
                i+=1;
            }
            int down=1;
             while(i<n && rat[i]<rat[i-1])
            {
                sum+=down;
                down+=1;
                i+=1;
            }
            if(peak<down)
            {
                sum=sum+(down-peak);
            }
        }
        return sum;
    }
}