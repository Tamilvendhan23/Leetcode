class Solution {
    public int findCenter(int[][] A) {
        return A[0][0] == A[1][0] || A[0][0] == A[1][1] ? A[0][0] : A[0][1];
    }
}