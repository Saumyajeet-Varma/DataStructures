import java.util.*;

class MST {
    // Adjacency entries are {neighbor, weight}; graph is undirected.
    public int primsAlgorithm(int vertices, List<List<int[]>> adj) {
        boolean[] visited = new boolean[vertices];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{0, 0});
        int total = 0, count = 0;
        while (!pq.isEmpty()) {
            int[] item = pq.remove();
            int weight = item[0], node = item[1];
            if (visited[node]) continue;
            visited[node] = true;
            total += weight;
            count++;
            for (int[] edge : adj.get(node))
                if (!visited[edge[0]]) pq.add(new int[]{edge[1], edge[0]});
        }
        return count == vertices ? total : -1; // -1 means disconnected graph
    }

    public int kruskalsAlgorithm(int vertices, List<int[]> edges) {
        // Each edge is {u, v, weight}.
        List<int[]> sorted = new ArrayList<>(edges);
        sorted.sort(Comparator.comparingInt(e -> e[2]));
        DisjointSet ds = new DisjointSet(vertices);
        int total = 0, selected = 0;
        for (int[] edge : sorted) {
            if (ds.findParent(edge[0]) != ds.findParent(edge[1])) {
                ds.unionBySize(edge[0], edge[1]);
                total += edge[2];
                selected++;
            }
        }
        return selected == vertices - 1 ? total : (vertices <= 1 ? 0 : -1);
    }
}
