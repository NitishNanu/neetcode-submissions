class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLen=-1;
        int begin=-1;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(isPalindrome(s,i,j)){
                    int len = j-i+1;
                    if(len > maxLen){
                        maxLen = len;
                        begin = i;
                    }
                }
            }
        }

        return s.substring(begin, begin+maxLen);
    }

    public boolean isPalindrome(String s, int i, int j){
        while(i<=j){
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;j--;
        }
        return true;
    }
}
