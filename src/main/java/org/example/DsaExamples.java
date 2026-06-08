package org.example;

import java.util.*;

/**
 * Runnable DSA examples — every method here matches a section in CHEATSHEET.md.
 * Run this file and read each printed line next to the code that produced it.
 *
 *   javac -d out src/main/java/org/example/DsaExamples.java
 *   java -cp out org.example.DsaExamples
 */
public class DsaExamples {

    public static void main(String[] args) {
        line("1. Two Sum (HashMap)");
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]

        line("2. Two pointers — pair sum in SORTED array");
        System.out.println(Arrays.toString(pairSumSorted(new int[]{1, 3, 4, 5, 7}, 9))); // [2, 3] (4+5=9)

        line("3. Sliding window — longest substring without repeats");
        System.out.println(longestUnique("abcabcbb")); // 3

        line("4. Stack — valid parentheses");
        System.out.println(validParens("({[]})") + " / " + validParens("(]")); // true / false

        line("5. Binary search (sorted array)");
        System.out.println(binarySearch(new int[]{1, 3, 5, 7, 9}, 7)); // 3

        line("6. Kadane — maximum subarray sum");
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6

        line("7. Linked list — reverse");
        ListNode head = build(1, 2, 3, 4, 5);
        print(reverse(head)); // 5 4 3 2 1

        line("8. Tree — BFS level order + max depth");
        TreeNode root = sampleTree();
        System.out.println(levelOrder(root)); // [[1], [2, 3], [4, 5]]
        System.out.println("depth = " + maxDepth(root)); // 3

        line("9. Heap — kth largest");
        System.out.println(kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2)); // 5

        line("10. DP — climbing stairs (ways to reach n)");
        System.out.println(climbStairs(5)); // 8

        line("11. Recursion — factorial");
        System.out.println(factorial(5)); // 120

        line("12. Backtracking — all subsets of [1,2,3]");
        System.out.println(subsets(new int[]{1, 2, 3}));
        // [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]

        line("12b. Backtracking — all permutations of [1,2,3]");
        System.out.println(permutations(new int[]{1, 2, 3}));
        // [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]

        line("13. Trie — insert cat/car/dog, query");
        Trie trie = new Trie();
        trie.insert("cat"); trie.insert("car"); trie.insert("dog");
        System.out.println("search(car)=" + trie.search("car")
                + " search(ca)=" + trie.search("ca")
                + " startsWith(ca)=" + trie.startsWith("ca")
                + " startsWith(z)=" + trie.startsWith("z"));
        // search(car)=true search(ca)=false startsWith(ca)=true startsWith(z)=false

        line("14. Union-Find — connected components of 6 nodes");
        // edges: 0-1, 1-2, 3-4  → groups {0,1,2} {3,4} {5} = 3 components
        UnionFind uf = new UnionFind(6);
        uf.union(0, 1); uf.union(1, 2); uf.union(3, 4);
        System.out.println("groups=" + uf.groups()
                + " connected(0,2)=" + uf.connected(0, 2)
                + " connected(0,5)=" + uf.connected(0, 5));
        // groups=3 connected(0,2)=true connected(0,5)=false
    }

    // ---- 1. HashMap ----
    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) return new int[]{seen.get(need), i};
            seen.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    // ---- 2. Two pointers ----
    static int[] pairSumSorted(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int sum = a[lo] + a[hi];
            if (sum == target) return new int[]{lo, hi};
            if (sum < target) lo++; else hi--;
        }
        return new int[]{-1, -1};
    }

    // ---- 3. Sliding window ----
    static int longestUnique(String s) {
        Set<Character> win = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            while (win.contains(s.charAt(right))) win.remove(s.charAt(left++));
            win.add(s.charAt(right));
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    // ---- 4. Stack ----
    static boolean validParens(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') st.push(c);
            else {
                if (st.isEmpty()) return false;
                char open = st.pop();
                if (c == ')' && open != '(') return false;
                if (c == ']' && open != '[') return false;
                if (c == '}' && open != '{') return false;
            }
        }
        return st.isEmpty();
    }

    // ---- 5. Binary search ----
    static int binarySearch(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;
            if (a[mid] < target) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    // ---- 6. Kadane ----
    static int maxSubArray(int[] nums) {
        int best = nums[0], cur = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    // ---- 7. Linked list ----
    static class ListNode { int val; ListNode next; ListNode(int v) { val = v; } }

    static ListNode reverse(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    static void print(ListNode n) {
        StringBuilder sb = new StringBuilder();
        while (n != null) { sb.append(n.val).append(' '); n = n.next; }
        System.out.println(sb.toString().trim());
    }

    // ---- 8. Tree ----
    static class TreeNode { int val; TreeNode left, right; TreeNode(int v) { val = v; } }

    static TreeNode sampleTree() {
        //        1
        //       / \
        //      2   3
        //     / \
        //    4   5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        return root;
    }

    static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode n = q.poll();
                level.add(n.val);
                if (n.left != null) q.offer(n.left);
                if (n.right != null) q.offer(n.right);
            }
            res.add(level);
        }
        return res;
    }

    static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    // ---- 9. Heap ----
    static int kthLargest(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) { pq.offer(x); if (pq.size() > k) pq.poll(); }
        return pq.peek();
    }

    // ---- 10. DP ----
    static int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) { int c = a + b; a = b; b = c; }
        return b;
    }

    // ---- 11. Recursion ----
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // ---- 12. Backtracking ----
    static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        subsetBacktrack(nums, 0, new ArrayList<>(), res);
        return res;
    }

    static void subsetBacktrack(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
        res.add(new ArrayList<>(path));                 // every node is a valid subset
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);                          // choose
            subsetBacktrack(nums, i + 1, path, res);    // explore (i+1 → no reuse)
            path.remove(path.size() - 1);               // un-choose
        }
    }

    static List<List<Integer>> permutations(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        permuteBacktrack(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }

    static void permuteBacktrack(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == nums.length) { res.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true;  path.add(nums[i]);                 // choose
            permuteBacktrack(nums, used, path, res);            // explore
            used[i] = false; path.remove(path.size() - 1);      // un-choose
        }
    }

    // ---- 13. Trie ----
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    static class Trie {
        private final TrieNode root = new TrieNode();

        void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (node.children[i] == null) node.children[i] = new TrieNode();
                node = node.children[i];
            }
            node.isWord = true;
        }

        boolean search(String word)       { TrieNode n = walk(word); return n != null && n.isWord; }
        boolean startsWith(String prefix) { return walk(prefix) != null; }

        private TrieNode walk(String s) {
            TrieNode node = root;
            for (char c : s.toCharArray()) {
                node = node.children[c - 'a'];
                if (node == null) return null;
            }
            return node;
        }
    }

    // ---- 14. Union-Find ----
    static class UnionFind {
        private final int[] parent, rank;
        private int count;

        UnionFind(int n) {
            parent = new int[n];
            rank   = new int[n];
            count  = n;
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);   // path compression
            return parent[x];
        }

        void union(int a, int b) {
            int ra = find(a), rb = find(b);
            if (ra == rb) return;
            if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) rank[ra]++;
            count--;
        }

        boolean connected(int a, int b) { return find(a) == find(b); }
        int groups() { return count; }
    }

    static void line(String title) {
        System.out.println("\n=== " + title + " ===");
    }
}
