class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        int[] inDegree = new int[numCourses];

        for(int i=0;i<numCourses;i++) adj.add(new ArrayList<>());

        for(int[] p : prerequisites){
            inDegree[p[1]]++;
            adj.get(p[0]).add(p[1]);
        }

        for(int i=0;i<numCourses;i++){
            if(inDegree[i] == 0) q.offer(i);
        }
        int finish = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            finish++;

            for(int nbr : adj.get(curr)){
                inDegree[nbr]--;
                if(inDegree[nbr] == 0){
                    q.offer(nbr);
                }
            }
        }
        return finish == numCourses;
    }
}
