class Solution {
    boolean [][]make;
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n=s.length();
        int len = sub.length();
        make = new boolean[75][75];
        for(char[] map:mappings){
            make[map[0]-'0'][map[1]-'0'] = true;
        }

        for(int i=0;i+len<=n;i++){
            if(isOk(s,sub,i,len))return true;
        }
        return false;

    }
    private boolean isOk(String s,String sub,int start,int len){
        for(int i=0;i<len;i++){
            char u = sub.charAt(i);
            char v = s.charAt(i+start);
            if(u!=v && !make[u-'0'][v-'0'])return false;
        }   
        return true;
    }
}
