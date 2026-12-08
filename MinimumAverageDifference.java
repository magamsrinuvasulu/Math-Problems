class MinimumAverageDifference{
    public int minimumAverageDifference(int[] nums) {
                long sum=0,left=0;
        for(int n:nums)
        sum+=n;
        long min=Long.MAX_VALUE;
        int n=nums.length;
        int ans=0;
        for(int i=0;i<n;i++){
            left+=nums[i];
            long right=sum-left;
            long a=left/(i+1);
            long b=(i==n-1)?0:right/(n-i-1);
            long diff=Math.abs(a-b);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}