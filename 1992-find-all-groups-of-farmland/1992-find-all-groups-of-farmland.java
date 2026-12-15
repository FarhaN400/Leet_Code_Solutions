class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(land[i][j] == 0) continue;
                if(i > 0 && land[i-1][j] == 1) continue;
                if(j > 0 && land[i][j-1] == 1) continue;
                int r = i;
                int c = j;
                while(r + 1 < m && land[r+1][c] == 1){
                    r++;
                }
                while(c + 1 < n && land[r][c+1] == 1){
                    c++;
                }
                ans.add(new int[]{i,j,r,c});
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}