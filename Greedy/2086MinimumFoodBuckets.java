class Solution {
    public int minimumBuckets(String hama) {
        int n=hama.length();
        if(n==1 && hama.charAt(0)=='H')return -1;
        if(n==2 && hama.charAt(0)=='H' && hama.charAt(1)=='H')return -1;
        char[] ham = hama.toCharArray();
        for(int i=2;i<n;i++){
            if(ham[i-1]=='H' && ham[i]=='H' && ham[i-2]=='H')return -1;
        }
        int ans = 0;
        for(int i=0;i<n;i++){
            if(ham[i]=='H'){
                if(!isOk(ham,i)){
                    if(i+1<n && ham[i+1]=='.'){
                        ham[i+1]='f';
                        ans++;
                    }else if(i-1 >=0 && ham[i-1]=='.'){
                        ham[i-1]='f';
                        ans++;
                    }else{
                        return -1;
                    }
                }
            }
        }
        return ans;

    }
    private boolean isOk(char[] s,int ind){
        boolean res = false;
        if(ind>0){
            if(s[ind-1]=='f')return true;
        }
        if(ind+1<s.length){
            if(s[ind+1]=='f')return true;
        }
        return false;
    }
}
