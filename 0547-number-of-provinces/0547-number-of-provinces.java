class Solution {
    public int findCircleNum(int[][] m) {
        int c=0;
        Map<Integer,List<Integer>> g =new HashMap<>();
        int nv = m.length;
        for(int i=0;i<nv;i++){
            g.put(i,new ArrayList<>());
        }
        for(int i=0;i<nv;i++){
            for(int j=0;j<m[i].length;j++){
                if(m[i][j]==1){
                    g.get(i).add(j);
                }
            }
        }
        Set<Integer> vis = new HashSet<>();
        for(int i=0;i<nv;i++){
            if(!vis.contains(i)){
                c++;
                dfs(g,vis,i);
            }
        }
        return c;
    }
    static void dfs(Map<Integer,List<Integer>> g,Set<Integer> vis,int i){
        if(vis.contains(i)) return;
        vis.add(i);
        for(int x:g.get(i)){
            dfs(g,vis,x);
        }
    }
}