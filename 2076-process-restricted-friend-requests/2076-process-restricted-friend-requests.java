class Solution {
    private int[] parent;

    private int find(int i) {
        while (parent[i] != i) i = parent[i] = parent[parent[i]];
        return i;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = IntStream.range(0, n).toArray();

        BitSet[] friends = new BitSet[n], banned = new BitSet[n];
        for (int i = 0; i < n; i++) {
            friends[i] = new BitSet(n);  // friends[b]: the group of leader b, bit i is person i
            friends[i].set(i);
            banned[i] = new BitSet(n);  // banned[b]: everyone that group cannot take in
        }
        for (int[] restriction : restrictions) {
            int x = restriction[0], y = restriction[1];
            banned[x].set(y);
            banned[y].set(x);
        }

        boolean[] result = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int u = find(requests[j][0]), v = find(requests[j][1]);
            boolean ok = !friends[u].intersects(banned[v]);  // nobody in one group is banned for the other
            if (ok) {
                parent[v] = u;  // the two groups join
                friends[u].or(friends[v]);
                banned[u].or(banned[v]);
            }
            result[j] = ok;
        }
        return result;
    }
}