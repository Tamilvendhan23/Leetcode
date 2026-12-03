import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroup = m;
        for (int i = 0; i < n; i++)
            if (group[i] == -1)
                group[i] = nextGroup++;

        int totalGroups = nextGroup;

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        for (int g = 0; g < totalGroups; g++) groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                itemGraph.get(j).add(i);
                itemIndegree[i]++;
                if (group[j] != group[i]) {
                    groupGraph.get(group[j]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        if (itemOrder.size() < n || groupOrder.size() < totalGroups)
            return new int[0];   // cycle detected

        List<List<Integer>> itemsByGroup = new ArrayList<>();
        for (int g = 0; g < totalGroups; g++) itemsByGroup.add(new ArrayList<>());
        for (int item : itemOrder)
            itemsByGroup.get(group[item]).add(item);

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder)
            for (int item : itemsByGroup.get(g))
                result[idx++] = item;
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        List<Integer> order = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        for (int v = 0; v < graph.size(); v++)
            if (indegree[v] == 0)
                queue.offer(v);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : graph.get(u))
                if (--indegree[v] == 0)
                    queue.offer(v);
        }
        return order;
    }
}