class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length, cols = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (land[r][c] == 1) {  // the top left corner of a new field
                    int r2 = r, c2 = c;
                    for (; r2 < rows && land[r2][c] == 1; r2++) {
                        for (c2 = c; c2 < cols && land[r2][c2] == 1; c2++) {
                            land[r2][c2] = 0;
                        }
                    }
                    ans.add(new int[] {r, c, r2 - 1, c2 - 1});
                }
            }
        }
        return ans.toArray(new int[0][]);
    }
}