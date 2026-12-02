import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        
        // Initialize each index as its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        
        // Union connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        
        // Group characters by their root parent using a min-heap
        Map<Integer, PriorityQueue<Character>> componentMap = new HashMap<>();
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentMap.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(chars[i]);
        }
        
        // Build the lexicographically smallest string
        for (int i = 0; i < n; i++) {
            int root = find(i);
            chars[i] = componentMap.get(root).poll();
        }
        
        return new String(chars);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}
