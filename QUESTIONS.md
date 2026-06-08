# DSA — Practice Questions (Easy → Hard)

Try each yourself first. Then open **Show Answer**. Each answer says *which pattern*
it uses (see `CHEATSHEET.md`). Code is in Java.

---

## EASY

### Q1. Reverse a string
Input `"hello"` → Output `"olleh"`.
<details><summary>Show Answer (Two pointers / StringBuilder)</summary>

```java
String reverse(String s) {
    return new StringBuilder(s).reverse().toString();
}
// or manual two-pointer:
String reverseManual(String s) {
    char[] c = s.toCharArray();
    int lo = 0, hi = c.length - 1;
    while (lo < hi) { char t = c[lo]; c[lo++] = c[hi]; c[hi--] = t; }
    return new String(c);
}
```
**O(n) time, O(n) space.**
</details>

### Q2. Is a number even or count digits
<details><summary>Show Answer</summary>

```java
boolean isEven(int n) { return n % 2 == 0; }
int countDigits(int n) {
    n = Math.abs(n); int count = 0;
    do { count++; n /= 10; } while (n > 0);
    return count;
}
```
</details>

### Q3. Find the maximum in an array
<details><summary>Show Answer (one pass)</summary>

```java
int max(int[] a) {
    int m = a[0];
    for (int x : a) m = Math.max(m, x);
    return m;
}
```
**O(n) time, O(1) space.**
</details>

### Q4. Check if a string is a palindrome
`"racecar"` → true, `"hello"` → false.
<details><summary>Show Answer (Two pointers)</summary>

```java
boolean isPalindrome(String s) {
    int lo = 0, hi = s.length() - 1;
    while (lo < hi) if (s.charAt(lo++) != s.charAt(hi--)) return false;
    return true;
}
```
**O(n) time, O(1) space.**
</details>

### Q5. Count frequency of characters
`"aabbbc"` → `{a=2, b=3, c=1}`.
<details><summary>Show Answer (HashMap counting)</summary>

```java
Map<Character,Integer> freq(String s) {
    Map<Character,Integer> m = new HashMap<>();
    for (char c : s.toCharArray()) m.put(c, m.getOrDefault(c, 0) + 1);
    return m;
}
```
</details>

---

## MEDIUM

### Q6. Two Sum — return indices of two numbers adding to target
`nums=[2,7,11,15], target=9` → `[0,1]`.
<details><summary>Show Answer (HashMap)</summary>

```java
int[] twoSum(int[] nums, int target) {
    Map<Integer,Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int need = target - nums[i];
        if (seen.containsKey(need)) return new int[]{seen.get(need), i};
        seen.put(nums[i], i);
    }
    return new int[]{-1,-1};
}
```
**O(n) time, O(n) space.** Brute force (two loops) would be O(n²).
</details>

### Q7. Valid Parentheses
`"({[]})"` → true, `"(]"` → false.
<details><summary>Show Answer (Stack)</summary>

```java
boolean valid(String s) {
    Deque<Character> st = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
        if (c=='('||c=='['||c=='{') st.push(c);
        else {
            if (st.isEmpty()) return false;
            char open = st.pop();
            if (c==')'&&open!='(') return false;
            if (c==']'&&open!='[') return false;
            if (c=='}'&&open!='{') return false;
        }
    }
    return st.isEmpty();
}
```
**O(n) time, O(n) space.**
</details>

### Q8. Longest substring without repeating characters
`"abcabcbb"` → 3 (`"abc"`).
<details><summary>Show Answer (Sliding window)</summary>

```java
int lengthOfLongest(String s) {
    Set<Character> win = new HashSet<>();
    int left = 0, best = 0;
    for (int right = 0; right < s.length(); right++) {
        while (win.contains(s.charAt(right))) win.remove(s.charAt(left++));
        win.add(s.charAt(right));
        best = Math.max(best, right - left + 1);
    }
    return best;
}
```
**O(n) time, O(n) space.**
</details>

### Q9. Group anagrams
`["eat","tea","tan","ate"]` → `[["eat","tea","ate"],["tan"]]`.
<details><summary>Show Answer (HashMap with sorted key)</summary>

```java
List<List<String>> groupAnagrams(String[] words) {
    Map<String, List<String>> groups = new HashMap<>();
    for (String w : words) {
        char[] c = w.toCharArray(); Arrays.sort(c);
        String key = new String(c);                 // anagrams share this key
        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(w);
    }
    return new ArrayList<>(groups.values());
}
```
**O(n · k log k)** where k = word length.
</details>

### Q10. Reverse a linked list
<details><summary>Show Answer (Pointers)</summary>

```java
ListNode reverse(ListNode head) {
    ListNode prev = null, cur = head;
    while (cur != null) {
        ListNode next = cur.next;
        cur.next = prev;
        prev = cur;
        cur = next;
    }
    return prev;
}
```
**O(n) time, O(1) space.**
</details>

### Q11. Binary search in a sorted array
<details><summary>Show Answer</summary>

```java
int search(int[] a, int target) {
    int lo = 0, hi = a.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (a[mid] == target) return mid;
        if (a[mid] < target) lo = mid + 1; else hi = mid - 1;
    }
    return -1;
}
```
**O(log n) time, O(1) space.**
</details>

### Q12. Find the middle of a linked list
<details><summary>Show Answer (Fast/slow pointers)</summary>

```java
ListNode middle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
    return slow;
}
```
**O(n) time, O(1) space.**
</details>

### Q13. Maximum subarray sum (Kadane's algorithm)
`[-2,1,-3,4,-1,2,1,-5,4]` → 6 (`[4,-1,2,1]`).
<details><summary>Show Answer (DP idea / running sum)</summary>

```java
int maxSubArray(int[] nums) {
    int best = nums[0], cur = nums[0];
    for (int i = 1; i < nums.length; i++) {
        cur = Math.max(nums[i], cur + nums[i]);  // extend or restart
        best = Math.max(best, cur);
    }
    return best;
}
```
**O(n) time, O(1) space.**
</details>

---

## TREES / GRAPHS / HEAP

### Q14. Maximum depth of a binary tree
<details><summary>Show Answer (Recursion)</summary>

```java
int maxDepth(TreeNode root) {
    if (root == null) return 0;
    return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
}
```
**O(n) time.**
</details>

### Q15. Level order traversal of a binary tree
<details><summary>Show Answer (BFS with queue)</summary>

```java
List<List<Integer>> levelOrder(TreeNode root) {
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
            if (n.left  != null) q.offer(n.left);
            if (n.right != null) q.offer(n.right);
        }
        res.add(level);
    }
    return res;
}
```
**O(n) time.**
</details>

### Q16. Number of islands (grid of '1' land / '0' water)
<details><summary>Show Answer (DFS on grid)</summary>

```java
int numIslands(char[][] grid) {
    int count = 0;
    for (int r = 0; r < grid.length; r++)
        for (int c = 0; c < grid[0].length; c++)
            if (grid[r][c] == '1') { count++; sink(grid, r, c); }
    return count;
}
void sink(char[][] g, int r, int c) {
    if (r<0||c<0||r>=g.length||c>=g[0].length||g[r][c]!='1') return;
    g[r][c] = '0';                       // mark visited
    sink(g,r+1,c); sink(g,r-1,c); sink(g,r,c+1); sink(g,r,c-1);
}
```
**O(rows·cols) time.**
</details>

### Q17. Kth largest element in an array
`[3,2,1,5,6,4], k=2` → 5.
<details><summary>Show Answer (Min-heap of size k)</summary>

```java
int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    for (int x : nums) { pq.offer(x); if (pq.size() > k) pq.poll(); }
    return pq.peek();
}
```
**O(n log k) time.**
</details>

### Q18. Climbing stairs (1 or 2 steps at a time, how many ways to reach n)
<details><summary>Show Answer (DP — it's Fibonacci)</summary>

```java
int climbStairs(int n) {
    if (n <= 2) return n;
    int a = 1, b = 2;
    for (int i = 3; i <= n; i++) { int c = a + b; a = b; b = c; }
    return b;
}
```
**O(n) time, O(1) space.**
</details>

---

## BACKTRACKING / TRIE / UNION-FIND

### Q19. Generate all subsets of an array
`[1,2,3]` → `[[],[1],[1,2],[1,2,3],[1,3],[2],[2,3],[3]]`.
<details><summary>Show Answer (Backtracking)</summary>

```java
List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    backtrack(nums, 0, new ArrayList<>(), res);
    return res;
}
void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
    res.add(new ArrayList<>(path));              // record current subset
    for (int i = start; i < nums.length; i++) {
        path.add(nums[i]);                       // choose
        backtrack(nums, i + 1, path, res);       // explore
        path.remove(path.size() - 1);            // un-choose
    }
}
```
**O(2ⁿ) subsets** — listing everything is inherently exponential.
</details>

### Q20. Generate all permutations of an array
`[1,2,3]` → 6 orderings.
<details><summary>Show Answer (Backtracking with used[])</summary>

```java
List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    backtrack(nums, new boolean[nums.length], new ArrayList<>(), res);
    return res;
}
void backtrack(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
    if (path.size() == nums.length) { res.add(new ArrayList<>(path)); return; }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        used[i] = true;  path.add(nums[i]);             // choose
        backtrack(nums, used, path, res);               // explore
        used[i] = false; path.remove(path.size() - 1);  // un-choose
    }
}
```
**O(n!) permutations.**
</details>

### Q21. Letter combinations of a phone number
`"23"` → `["ad","ae","af","bd","be","bf","cd","ce","cf"]` (2=abc, 3=def).
<details><summary>Show Answer (Backtracking)</summary>

```java
String[] MAP = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
List<String> letterCombinations(String digits) {
    List<String> res = new ArrayList<>();
    if (digits.isEmpty()) return res;
    backtrack(digits, 0, new StringBuilder(), res);
    return res;
}
void backtrack(String digits, int idx, StringBuilder path, List<String> res) {
    if (idx == digits.length()) { res.add(path.toString()); return; }
    for (char c : MAP[digits.charAt(idx) - '0'].toCharArray()) {
        path.append(c);                                 // choose
        backtrack(digits, idx + 1, path, res);          // explore
        path.deleteCharAt(path.length() - 1);           // un-choose
    }
}
```
</details>

### Q22. Implement a Trie (insert / search / startsWith)
<details><summary>Show Answer (Trie)</summary>

```java
class TrieNode { TrieNode[] children = new TrieNode[26]; boolean isWord; }
class Trie {
    private final TrieNode root = new TrieNode();
    void insert(String w) {
        TrieNode n = root;
        for (char c : w.toCharArray()) {
            int i = c - 'a';
            if (n.children[i] == null) n.children[i] = new TrieNode();
            n = n.children[i];
        }
        n.isWord = true;
    }
    boolean search(String w)       { TrieNode n = walk(w); return n != null && n.isWord; }
    boolean startsWith(String p)   { return walk(p) != null; }
    private TrieNode walk(String s) {
        TrieNode n = root;
        for (char c : s.toCharArray()) { n = n.children[c - 'a']; if (n == null) return null; }
        return n;
    }
}
```
**O(length of word)** per operation.
</details>

### Q23. Number of connected components in an undirected graph
`n=5, edges=[[0,1],[1,2],[3,4]]` → 2 components: `{0,1,2}` and `{3,4}`.
<details><summary>Show Answer (Union-Find)</summary>

```java
int countComponents(int n, int[][] edges) {
    int[] parent = new int[n];
    for (int i = 0; i < n; i++) parent[i] = i;
    int count = n;
    for (int[] e : edges) {
        int ra = find(parent, e[0]), rb = find(parent, e[1]);
        if (ra != rb) { parent[ra] = rb; count--; }   // merge → one fewer group
    }
    return count;
}
int find(int[] parent, int x) {
    while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }  // path compression
    return x;
}
```
**~O(n + edges)** with path compression. (Could also solve with BFS/DFS + visited.)
</details>

### Q24. Detect a cycle in an undirected graph
<details><summary>Show Answer (Union-Find)</summary>

```java
boolean hasCycle(int n, int[][] edges) {
    int[] parent = new int[n];
    for (int i = 0; i < n; i++) parent[i] = i;
    for (int[] e : edges) {
        int ra = find(parent, e[0]), rb = find(parent, e[1]);
        if (ra == rb) return true;       // both ends already in same set → edge closes a cycle
        parent[ra] = rb;
    }
    return false;
}
```
**Key idea:** if an edge connects two nodes that are *already* in the same group, that
edge forms a cycle.
</details>

---

## THEORY (likely spoken questions)

<details><summary>Array vs LinkedList?</summary>
Array: fast index access O(1), but insert/delete in the middle is O(n). LinkedList:
O(1) insert/delete at ends if you have the node, but no index access (O(n) to find).
</details>

<details><summary>HashMap — how does it work / why O(1)?</summary>
It hashes the key to a bucket. Average get/put is O(1). Worst case O(n) if many keys
collide into the same bucket (Java uses a tree inside a bucket past a threshold → O(log n)).
</details>

<details><summary>Stack vs Queue?</summary>
Stack = LIFO (last in, first out) — like a stack of plates. Queue = FIFO (first in,
first out) — like a line at a shop. Use `ArrayDeque` for both in Java.
</details>

<details><summary>When is recursion bad?</summary>
Deep recursion can blow the call stack (StackOverflowError) and may recompute work
(use DP/memoization). Convert to a loop or add a `memo` array when needed.
</details>

<details><summary>BFS vs DFS?</summary>
BFS uses a queue, explores level by level — best for shortest path in an unweighted
graph. DFS uses recursion/stack, goes deep first — best for "explore everything",
cycle detection, connected components.
</details>

<details><summary>What is a stable sort? Is Java's sort stable?</summary>
Stable = equal elements keep their original relative order. `Arrays.sort` on objects
(and `Collections.sort`) is stable (merge sort). `Arrays.sort` on primitives is not
(dual-pivot quicksort) but it doesn't matter for primitives.
</details>

<details><summary>Backtracking vs Dynamic Programming?</summary>
Both explore choices. Backtracking <b>lists all valid answers</b> (subsets, permutations,
board configs) by choose → recurse → un-choose, and is usually exponential. DP <b>counts
or optimizes</b> (min/max/number of ways) and reuses overlapping sub-answers (memo/table).
</details>

<details><summary>Why use a Trie instead of a HashSet of words?</summary>
A HashSet answers "is this exact word present?" fast, but can't answer "is there any word
with this <i>prefix</i>?" without scanning all words. A Trie shares common prefixes, so
prefix queries (autocomplete) are O(prefix length). Cost: more memory (a node per letter).
</details>

<details><summary>Union-Find vs BFS/DFS for connectivity?</summary>
Use Union-Find when edges arrive incrementally and you repeatedly ask "are X and Y
connected now?" — each query is ~O(1) with path compression + union by rank. Use BFS/DFS
when you have the whole graph at once and need actual paths or level distances.
</details>

<details><summary>What do "path compression" and "union by rank" do?</summary>
They keep the Union-Find trees flat. Path compression points nodes directly at the root
during find(); union by rank attaches the shorter tree under the taller one. Together they
make each operation effectively O(1) (inverse-Ackermann, &lt;5 for any real n).
</details>
