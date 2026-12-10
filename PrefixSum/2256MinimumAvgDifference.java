class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long []start= new long[n];
        long []last = new long[n];
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            start[i] = Math.round(sum/(i+1));
        }
        sum=0;
        int ans =0;
        long min = Long.MAX_VALUE;
        for(int i=n-1;i>=0;i--){
            sum+=nums[i];
            last[i] = Math.round(sum/(n-i));
            if(i+1<n){
                long dif = Math.abs(start[i]-last[i+1]);
                if(dif<=min){
                    min=dif;
                    ans = i;
                }
            }
        } 
        if(Math.abs(start[n-1])<min)ans = n-1;
        
        return ans;

    }
}
