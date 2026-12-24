class Solution {
    public int eggDrop(int n, int k) {

   int[] dp = new int[n+1];
   int moves = 0;

     while(dp[n] < k){
        moves++;
        for(int i = n; i >= 1; i--){
            dp[i] = dp[i] + dp[i-1] +1;;
        }
     }   
        return moves;
    }
}
