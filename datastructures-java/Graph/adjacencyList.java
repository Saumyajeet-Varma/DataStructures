import java.util.*;

class UndirectedAdjacencyList {
    public List<List<Integer>> unweightedAdjacencyList(int vertices, List<int[]> edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= vertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return adj;
    }

    public List<List<int[]>> weightedAdjacencyList(int vertices, List<int[]> edges) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= vertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }
        return adj;
    }
}

class DirectedAdjacencyList {
    public List<List<Integer>> unweightedAdjacencyList(int vertices, List<int[]> edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= vertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) adj.get(edge[0]).add(edge[1]);
        return adj;
    }

    public List<List<int[]>> weightedAdjacencyList(int vertices, List<int[]> edges) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= vertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
        return adj;
    }
}
