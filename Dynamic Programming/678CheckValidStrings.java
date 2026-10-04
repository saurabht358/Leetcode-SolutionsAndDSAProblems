class Solution {
    int[][] dp ;
    public boolean checkValidString(String s) {
        dp = new int[s.length()][100];
        return helper(s.toCharArray(),0,0)==1;
    }
    private int helper(char[] s,int ind,int cnt){
        if(ind==s.length){
            return cnt==0?1:-1;
        }
        if(cnt<0)return -1;
        if(dp[ind][cnt]!=0)return dp[ind][cnt];
        if(s[ind]!='*'){
            int pcnt = cnt;
            if(s[ind]=='('){
                cnt++;
            }else{
                cnt--;
            }
            boolean res;
            if(cnt<0){
                dp[ind][pcnt] = -1;
                return -1;
            }
            dp[ind][pcnt] = helper(s,ind+1,cnt);
            return dp[ind][pcnt];
        }else{
            if(helper(s,ind+1,cnt+1)==1){
                dp[ind][cnt] = 1;
                return 1;
            }
            if(helper(s,ind+1,cnt-1)==1){
                dp[ind][cnt] = 1;
                return 1;
            }
            dp[ind][cnt] = helper(s,ind+1,cnt);
            return dp[ind][cnt];
        }
    
    }
}
