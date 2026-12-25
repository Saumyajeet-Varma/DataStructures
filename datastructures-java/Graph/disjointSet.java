class DisjointSet {
    private final int[] rank, size, parent;

    public DisjointSet(int n) {
        rank = new int[n + 1];
        size = new int[n + 1];
        parent = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int findParent(int node) {
        if (parent[node] != node) parent[node] = findParent(parent[node]);
        return parent[node];
    }

    public void unionByRank(int u, int v) {
        int pu = findParent(u), pv = findParent(v);
        if (pu == pv) return;
        if (rank[pu] > rank[pv]) parent[pv] = pu;
        else if (rank[pu] < rank[pv]) parent[pu] = pv;
        else { parent[pv] = pu; rank[pu]++; }
    }

    public void unionBySize(int u, int v) {
        int pu = findParent(u), pv = findParent(v);
        if (pu == pv) return;
        if (size[pu] >= size[pv]) { parent[pv] = pu; size[pu] += size[pv]; }
        else { parent[pu] = pv; size[pv] += size[pu]; }
    }
}
