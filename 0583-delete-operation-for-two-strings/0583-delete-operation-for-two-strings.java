class Solution {
    public int minDistance(String s1, String s2) {
        int n1 = s1.length(),n2 = s2.length();
        int[][] dp = new int[n1+1][n2+1];
        int a1 = n1,a2=n2;
        for(int i=0;i<n1;i++){
            dp[i][n2] = a1--;
        }
        for(int i=0;i<n2;i++){
            dp[n1][i] = a2--;
        }

        for(int i=n1-1;i>=0;i--){
            for(int j=n2-1;j>=0;j--){
                if(s1.charAt(i)==s2.charAt(j)){
                    dp[i][j] = dp[i+1][j+1];
                }else{
                    dp[i][j] = 1+Math.min(dp[i+1][j],dp[i][j+1]);
                }
            }
        }
        return dp[0][0];
       

    }
}