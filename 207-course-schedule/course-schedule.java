class Solution {
    public static boolean isCycleDirected(List<Integer>[] adjList, int curr, boolean vis[], boolean[] stack) {
        vis[curr] = true;
        stack[curr] = true;

        for (int i = 0; i < adjList[curr].size(); i++) {
            if (stack[adjList[curr].get(i)]) {
                return true;
            } else if (!vis[adjList[curr].get(i)] && isCycleDirected(adjList, adjList[curr].get(i), vis, stack)) {
                return true;
            }
        }

        stack[curr] = false;
        return false;
    }
    
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] adjList = new ArrayList[numCourses];
        boolean[] vis = new boolean[numCourses];
        boolean[] stack = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int i = 0; i < prerequisites.length; i++) {
            int idx = prerequisites[i][1];
            adjList[idx].add(prerequisites[i][0]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!vis[i]) {
                if(isCycleDirected(adjList, i, vis, stack)) {
                    return false;
                }
            }
        }

        return true;
    }
}