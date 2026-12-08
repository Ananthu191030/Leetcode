class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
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
    while (!q.isEmpty()) {
        int cur = q.poll();
        taken++;
        for (int nb : adj.get(cur)) {
            if (--ind[nb] == 0) q.add(nb);   
        }
    }
    return taken == numCourses;
    }
}