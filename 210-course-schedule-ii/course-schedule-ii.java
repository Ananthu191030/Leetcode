class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();
        int ind[]=new int[numCourses];
        for(int i=0;i<numCourses;i++) adj.add(new ArrayList<>());
        for(int pre[]:prerequisites){
            adj.get(pre[1]).add(pre[0]);
            ind[pre[0]]++;
        }
          Queue<Integer> q = new LinkedList<>();
    for (int i = 0; i < numCourses; i++)
        if (ind[i] == 0) q.add(i);   

    int taken = 0;
    int order[]=new int[numCourses];
    while (!q.isEmpty()) {
        int cur = q.poll();
        order[taken++]=cur;;
        for (int nb : adj.get(cur)) {
            if (--ind[nb] == 0) q.add(nb);   
        }
    }
    return taken == numCourses? order : new int[0];
    }
}