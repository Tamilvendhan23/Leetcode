class Solution {
    private int n;
    private int[] pre , score , memo;
    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        pre = new int[n];
        for(int[] e: edges) pre[e[1]] |= 1<< e[0];
        memo = new int[1<<n];

        return dfs(0 ,1);
    }
    private int dfs(int mask, int pos){
        if(pos > n){
            return 0;
        }
        if(memo[mask] != 0) return memo[mask];
        int best = 0;
        for(int i= 0;i< n;i++){
            if((mask & (1<<i)) != 0) continue ;
            if((pre[i] & mask) != pre[i]) continue ;
            best = Math.max(best , score[i] * pos + dfs(mask | (1 << i) , pos + 1)); 
        }
        return memo[mask] = best;
    }
}