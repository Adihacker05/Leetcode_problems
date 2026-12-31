class Solution {
    public int maxScore(int[] card, int k) {
        int r=card.length-1;
        int lsum=0;
        int rsum=0;
        int maxsum=0;
        for(int i=0;i<k;i++)
        {
            lsum=lsum+card[i];
            maxsum=lsum;
        }
        for(int j=k-1;j>=0;j--)
        {
            lsum=lsum-card[j];
            rsum=rsum+card[r];
            r-=1;
            maxsum=Math.max(maxsum,lsum+rsum);
        }
        return maxsum;
    }
}