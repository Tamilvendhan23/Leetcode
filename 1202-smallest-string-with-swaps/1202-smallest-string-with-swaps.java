class DSU {
    private final int[] parent, rank;

    DSU(int n) {
        parent = IntStream.range(0, n).toArray();
        rank = new int[n];
    }

    int find(int x) {
        while (parent[x] != x) x = parent[x] = parent[parent[x]];
        return x;
    }

    void union(int x, int y) {
        x = find(x);
        y = find(y);
        if (x == y) return;
        if (rank[x] < rank[y]) {
            int t = x;
            x = y;
            y = t;
        }
        parent[y] = x;  // lower tree goes under the higher one
        if (rank[x] == rank[y]) rank[x]++;
    }
}

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) dsu.union(pair.get(0), pair.get(1));

        int[] root = IntStream.range(0, n).map(dsu::find).toArray();  // root[i]: the root of i's group
        StringBuilder[] letters = new StringBuilder[n];  // letters[root]: the letters of its group
        for (int i = 0; i < n; i++) {
            if (letters[root[i]] == null) letters[root[i]] = new StringBuilder();
            letters[root[i]].append(s.charAt(i));
        }
        for (StringBuilder chars : letters) {
            if (chars == null) continue;
            char[] sorted = chars.toString().toCharArray();
            Arrays.sort(sorted);
            chars.setLength(0);
            chars.append(sorted).reverse();  // the smallest letter ends on top
        }
        StringBuilder result = new StringBuilder(n);
        for (int r : root) {
            StringBuilder chars = letters[r];
            result.append(chars.charAt(chars.length() - 1));
            chars.setLength(chars.length() - 1);
        }
        return result.toString();
    }
}