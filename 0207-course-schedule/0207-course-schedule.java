class Solution {
    public boolean canFinish(int nv, int[][] pre) {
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
        Set<Integer> vis  = new HashSet<>();
        Set<Integer> inRec = new HashSet<>();
        for(int i=0;i<nv;i++){
            if(!vis.contains(i)&&dfs(g,i,vis,inRec)){
                return false;
            }
        }
        return true;
    }
    static boolean dfs(Map<Integer,List<Integer>> g,int i,Set<Integer> vis,Set<Integer> inRec){
        if(inRec.contains(i)) return true;
        if(vis.contains(i)) return false;
        vis.add(i);
        inRec.add(i);
        for(int v:g.get(i)){
            if(dfs(g,v,vis,inRec)) return true;
        }
        inRec.remove(i);
        return false;
    }
    }
