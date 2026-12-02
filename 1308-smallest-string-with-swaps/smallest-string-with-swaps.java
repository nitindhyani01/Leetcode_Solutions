class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        
        List<List<Integer>> connections = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            connections.add(new ArrayList<>());
        }
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);
            connections.get(a).add(b);
            connections.get(b).add(a);
        }

        char[] result = s.toCharArray();
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            List<Integer> groupIndices = new ArrayList<>();
            List<Character> groupChars = new ArrayList<>();
            Queue<Integer> queue = new LinkedList<>();

            queue.add(i);
            visited[i] = true;

            while (!queue.isEmpty()) {
                int curr = queue.poll();
                groupIndices.add(curr);
                groupChars.add(s.charAt(curr));

                for (int neighbor : connections.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.add(neighbor);
                    }
                }
            }

            Collections.sort(groupIndices);
            Collections.sort(groupChars);

            for (int j = 0; j < groupIndices.size(); j++) {
                result[groupIndices.get(j)] = groupChars.get(j);
            }
        }
        return new String(result);
    }
}