import java.util.*;

class Solution {

    public boolean dfs(int s, int[] visited,
                       ArrayList<ArrayList<Integer>> adj) {
        visited[s] = 1;

        for (Integer nbr : adj.get(s)) {
            if (visited[nbr] == 1) {
                return true;
            }
            if (visited[nbr] == 0) {

                if (dfs(nbr, visited, adj)) {
                    return true;
                }
            }
        }
        visited[s] = 2;

        return false;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] p : prerequisites) {

            int course = p[0];
            int prerequisite = p[1];

            adj.get(prerequisite).add(course);
        }

        int[] visited = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {

            if (visited[i] == 0) {

                if (dfs(i, visited, adj)) {
                    return false;
                }
            }
        }

        return true;
    }
}