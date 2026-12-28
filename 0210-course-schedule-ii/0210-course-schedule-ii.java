class Solution {
    public int[] findOrder(int nv, int[][] pre) {
        Map<Integer,List<Integer>> g = new HashMap<>();
        int[] in = new int[nv];
        for(int i=0;i<nv;i++){
            g.put(i,new ArrayList<>());
        }
        for(int[] edge:pre){
            int u = edge[1],v=edge[0];
            g.get(u).add(v);
            in[v]++;
        }

        Queue<Integer> q = new LinkedList<>();
        Set<Integer> vis = new HashSet<>();
        for(int i=0;i<nv;i++){
            if(in[i]==0){
                q.add(i);
                vis.add(i);
            }
        }
        int[] ans = new int[nv];
        int i=0;
        int c=0;
        while(!q.isEmpty()){
            int fr = q.remove();
            c++;
            ans[i++] = fr;
            for(int v:g.get(fr)){
                if(!vis.contains(v)){
                    in[v]--;
                    if(in[v]==0) q.add(v);
                }
            }
        }
        if(c==nv) return ans;
        return new int[]{};

    }
}