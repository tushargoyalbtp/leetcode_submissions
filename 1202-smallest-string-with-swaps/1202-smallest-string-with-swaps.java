class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);
            adj.get(a).add(b);
            adj.get(b).add(a);
        }

        boolean[] visited = new boolean[n];
        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            List<Integer> component = new ArrayList<>();
            dfs(i, adj, visited, component);

            Collections.sort(component);

            char[] characters = new char[component.size()];
            for (int j = 0; j < component.size(); j++) {
                characters[j] = result[component.get(j)];
            }
            Arrays.sort(characters);

            for (int j = 0; j < component.size(); j++) {
                result[component.get(j)] = characters[j];
            }
        }

        return new String(result);
    }

    private void dfs(int start, List<List<Integer>> adj,
                     boolean[] visited, List<Integer> component) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            component.add(current);

            for (int neighbor : adj.get(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }
    }
}