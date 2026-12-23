class Solution {
    public int minGroups(int[][] arr) {
        int[] first = new int[arr.length];
        int[] second = new int[arr.length];
        int k=0;
        int j=0;
        int cnt=0;
        int maxcnt=0;

for(int i = 0; i < arr.length; i++) {
    first[i] = arr[i][0];
    second[i] = arr[i][1];
}

Arrays.sort(first);
Arrays.sort(second);

while(k<first.length)
{
    if(first[k]<=second[j])
    {
        cnt+=1;
        k+=1;
    }
    else
    {
        cnt-=1;
        j+=1;
    }
    maxcnt=Math.max(maxcnt,cnt);
}
return maxcnt;
    }
}