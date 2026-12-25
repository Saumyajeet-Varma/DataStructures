import java.util.*;

class UsingBFS {
    // Kahn's algorithm. Empty result indicates a directed cycle.
    public List<Integer> TopoSort(int vertices, List<int[]> edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());
        int[] indegree = new int[vertices];
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < vertices; i++) if (indegree[i] == 0) queue.add(i);
        List<Integer> topo = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.remove();
            topo.add(node);
            for (int next : adj.get(node)) if (--indegree[next] == 0) queue.add(next);
        }
        return topo.size() == vertices ? topo : new ArrayList<>();
    }
}

class UsingDFS {
    private boolean dfs(int node, List<List<Integer>> adj, int[] state, Deque<Integer> stack) {
        state[node] = 1; // currently visiting
        for (int next : adj.get(node)) {
            if (state[next] == 1) return false;
            if (state[next] == 0 && !dfs(next, adj, state, stack)) return false;
        }
        state[node] = 2;
        stack.push(node);
        return true;
    }

    public List<Integer> TopoSort(int vertices, List<int[]> edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());
        for (int[] edge : edges) adj.get(edge[0]).add(edge[1]);
        int[] state = new int[vertices];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < vertices; i++)
            if (state[i] == 0 && !dfs(i, adj, state, stack)) return new ArrayList<>();
        return new ArrayList<>(stack);
    }
}
