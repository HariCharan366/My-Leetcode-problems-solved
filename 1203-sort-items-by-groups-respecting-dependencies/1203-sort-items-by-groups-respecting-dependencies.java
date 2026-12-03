class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i = 0; i < n; i++) if (group[i] == -1) group[i] = m++;
        List<Integer>[] ig = new List[n], gg = new List[m], buckets = new List[m];
        Arrays.setAll(ig, i -> new ArrayList<>());
        Arrays.setAll(gg, i -> new ArrayList<>());
        Arrays.setAll(buckets, i -> new ArrayList<>());
        int[] id = new int[n], gd = new int[m];
        for(int v = 0; v < n;v++){
            for(int u: beforeItems.get(v)){
                ig[u].add(v);
                id[v]++;
                if(group[u] != group[v]){
                    gg[group[u]].add(group[v]);
                    gd[group[v]]++;
                }
            }
        }
        var io = topo(ig,id);
        var go = topo(gg,gd);
        if(io.isEmpty() || go.isEmpty()) return new int[0];
        io.forEach(i -> buckets[group[i]].add(i));
        return go.stream().flatMap(g -> buckets[g].stream()).mapToInt(i -> i).toArray();
    }
    private List<Integer> topo(List<Integer>[] g, int[] d){
        Queue<Integer> q = IntStream.range(0,d.length)
        .filter(i -> d[i] == 0)
        .boxed()
        .collect(Collectors.toCollection(ArrayDeque::new));
        List<Integer> res = new ArrayList<>();
        while(!q.isEmpty()){
            int u = q.poll();
            res.add(u);
            for(int v : g[u]) if (--d[v] == 0) q.offer(v);
        }
        return res.size() == d.length ? res : List.of();
    }
}