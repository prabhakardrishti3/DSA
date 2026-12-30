class Solution {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int n=grid.length;
        int[] rowmax=new int[n];
        int[] colmax=new int[n];
        for (int i=0;i<n;i++) {
            for (int j=0;j<n;j++) {
                rowmax[i]=Math.max(rowmax[i],grid[i][j]);
                colmax[i]=Math.max(colmax[i],grid[j][i]);
            }
        }
        int ans=0;    
        for (int i=0;i<n;i++) {
            for (int j=0;j<n;j++) {
                int allowed=Math.min(rowmax[i],colmax[j]);
                ans+=allowed-grid[i][j];
            }
        }   
        return ans;
    }
}