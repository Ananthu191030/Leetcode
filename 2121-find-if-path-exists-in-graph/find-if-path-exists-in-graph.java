class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());}
            for(int e[]:edges){
                adj.get(e[0]).add(e[1]);
                adj.get(e[1]).add(e[0]);
            }
        
        boolean vis[]=new boolean[n];
        return dfs(source,destination,n,adj,vis);
    }
    boolean dfs(int s, int d, int n, List<List<Integer>> adj,boolean vis[]){
        if(s==d) return true;
        vis[s]=true;
        for(int node:adj.get(s)){
            if(!vis[node]){
                if(dfs(node,d,n,adj,vis)) return true;
            }
        }
        return false;
    
}
}