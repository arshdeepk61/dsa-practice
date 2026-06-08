# DSA — Cheat Sheet (Simple Language, From Zero)

> **DSA = Data Structures + Algorithms.**
> A **data structure** is a *box* that holds data in a certain shape (list, map, stack...).
> An **algorithm** is a *recipe* — the steps to solve a problem (search, sort, etc.).
> Interviews = "pick the right box + the right recipe, and explain why."

This sheet uses **Java**. Read it top to bottom once (30 min). Then run the code in
`src/`, then do `QUESTIONS.md`.

---

## 0. Big-O — how to talk about speed

Big-O = "how does the work grow when the input gets bigger?" It ignores small details
and constants. `n` = size of the input.

| Big-O | Name | Meaning (plain) | Example |
|-------|------|-----------------|---------|
| `O(1)` | constant | same work always | array index `a[5]`, HashMap get |
| `O(log n)` | log | input **halves** each step | binary search |
| `O(n)` | linear | look at each item once | one simple loop |
| `O(n log n)` | linearithmic | good sorting | `Arrays.sort`, merge sort |
| `O(n²)` | quadratic | loop inside a loop | compare every pair |
| `O(2ⁿ)` | exponential | usually too slow | naive recursion (fibonacci) |

**Rules of thumb**
- Nested loops over the same data → multiply → `O(n²)`.
- Halving the search space → `log n`.
- Two **separate** loops → `O(n) + O(n) = O(n)` (drop constants).
- **Space** complexity = extra memory you create (a new array/map), not the input.

> Interview line: *"This is O(n) time and O(1) extra space."* Always state both.

---

## 1. Java collections — your toolbox

| Need | Use | Key methods | Speed |
|------|-----|-------------|-------|
| Resizable list | `ArrayList<T>` | `add, get(i), set, size, remove` | get/add end `O(1)` |
| Fast lookup by key | `HashMap<K,V>` | `put, get, containsKey, getOrDefault` | `O(1)` avg |
| Unique items | `HashSet<T>` | `add, contains, remove` | `O(1)` avg |
| Sorted keys | `TreeMap<K,V>` | `firstKey, ceilingKey, floorKey` | `O(log n)` |
| Stack (LIFO) | `Deque<T>` (`ArrayDeque`) | `push, pop, peek` | `O(1)` |
| Queue (FIFO) | `Deque<T>` (`ArrayDeque`) | `offer, poll, peek` | `O(1)` |
| Min/Max first | `PriorityQueue<T>` | `offer, poll, peek` | `O(log n)` |
| Linked list | `LinkedList<T>` | `addFirst, addLast, removeFirst` | `O(1)` ends |

```java
Map<String,Integer> count = new HashMap<>();
count.put("a", count.getOrDefault("a", 0) + 1);   // counting pattern

Deque<Integer> stack = new ArrayDeque<>();
stack.push(10); stack.push(20); stack.pop();        // 20 out (LIFO)

Deque<Integer> queue = new ArrayDeque<>();
queue.offer(10); queue.offer(20); queue.poll();     // 10 out (FIFO)

PriorityQueue<Integer> minHeap = new PriorityQueue<>();              // smallest first
PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b-a);  // largest first
```

**Array helpers**
```java
int[] a = {5,2,8};
Arrays.sort(a);                          // ascending, O(n log n)
int i = Arrays.binarySearch(a, 8);       // only on a SORTED array
int[] copy = Arrays.copyOf(a, a.length);
Arrays.fill(a, 0);
```

---

## 2. Arrays & Strings — basics

```java
int[] a = new int[5];          // [0,0,0,0,0]
String s = "hello";
char c = s.charAt(0);          // 'h'
int len = s.length();          // 5  (note: () for String, .length for array)
char[] chars = s.toCharArray();
String back = new String(chars);
String[] parts = "a,b,c".split(",");
```

**Strings are immutable** — building with `+` in a loop is slow `O(n²)`. Use `StringBuilder`:
```java
StringBuilder sb = new StringBuilder();
sb.append("x"); sb.append(5);
sb.reverse();
String result = sb.toString();
```

---

## 3. Two Pointers — pattern

**When:** sorted array, or comparing from both ends, or removing in place.
**Idea:** two indexes move toward each other (or one chases the other).

```java
// Is the array a palindrome? / pair that sums to target (sorted)
int lo = 0, hi = a.length - 1;
while (lo < hi) {
    int sum = a[lo] + a[hi];
    if (sum == target) return new int[]{lo, hi};
    if (sum < target) lo++;        // need bigger → move left up
    else hi--;                     // need smaller → move right down
}
```
Time `O(n)`, space `O(1)`. **Trigger words:** "sorted", "pair", "palindrome", "in place".

---

## 4. Sliding Window — pattern

**When:** "subarray / substring" with a condition (longest, shortest, sum, no repeats).
**Idea:** a window `[left..right]`; grow `right`, shrink `left` when the window breaks the rule.

```java
// Longest substring without repeating characters
int longestUnique(String s) {
    Set<Character> window = new HashSet<>();
    int left = 0, best = 0;
    for (int right = 0; right < s.length(); right++) {
        while (window.contains(s.charAt(right))) {   // shrink until valid
            window.remove(s.charAt(left++));
        }
        window.add(s.charAt(right));
        best = Math.max(best, right - left + 1);
    }
    return best;
}
```
Time `O(n)`. **Trigger words:** "substring", "subarray", "window", "consecutive".

---

## 5. HashMap patterns — the interview workhorse

```java
// Two Sum (unsorted) — O(n): remember numbers you've seen
int[] twoSum(int[] nums, int target) {
    Map<Integer,Integer> seen = new HashMap<>();   // value -> index
    for (int i = 0; i < nums.length; i++) {
        int need = target - nums[i];
        if (seen.containsKey(need)) return new int[]{seen.get(need), i};
        seen.put(nums[i], i);
    }
    return new int[]{-1,-1};
}
```
Use a HashMap to turn an `O(n²)` "check every pair" into `O(n)`: **trade memory for speed.**
Other uses: frequency counting, grouping (anagrams), detecting duplicates, caching.

---

## 6. Stack & Queue — patterns

**Stack (LIFO):** undo, matching brackets, "nearest previous bigger element", DFS.
```java
// Valid parentheses
boolean valid(String s) {
    Deque<Character> st = new ArrayDeque<>();
    Map<Character,Character> pair = Map.of(')','(', ']','[', '}','{');
    for (char c : s.toCharArray()) {
        if (pair.containsValue(c)) st.push(c);                 // opener
        else if (st.isEmpty() || st.pop() != pair.get(c)) return false;
    }
    return st.isEmpty();
}
```
**Queue (FIFO):** order of arrival, BFS (level-by-level).

---

## 7. Linked List — pattern

A chain of nodes; each node points to the `next`. No indexes — you walk it.
```java
class ListNode { int val; ListNode next; ListNode(int v){val=v;} }

// Reverse a linked list — the classic
ListNode reverse(ListNode head) {
    ListNode prev = null, cur = head;
    while (cur != null) {
        ListNode nextTmp = cur.next;  // save
        cur.next = prev;              // flip arrow
        prev = cur;                   // step prev
        cur = nextTmp;                // step cur
    }
    return prev;                      // new head
}
```
**Fast/slow pointers** (find middle, detect cycle):
```java
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
// slow is now at the middle; if fast ever == slow, there is a cycle
```

---

## 8. Recursion — how to think

Every recursion needs **(1) a base case** (when to stop) and **(2) a smaller step**
(call yourself on a smaller input).
```java
int factorial(int n) {
    if (n <= 1) return 1;            // base case
    return n * factorial(n - 1);     // smaller step
}
```
> Mental model: trust that the recursive call already returns the right answer for the
> smaller problem, then combine. This is the **"leap of faith."**

---

## 9. Binary Search — pattern

**When:** the data is **sorted** (or the answer is monotonic). Halve the space each step → `O(log n)`.
```java
int binarySearch(int[] a, int target) {
    int lo = 0, hi = a.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;       // avoids overflow
        if (a[mid] == target) return mid;
        if (a[mid] < target) lo = mid + 1;  // go right
        else hi = mid - 1;                  // go left
    }
    return -1;
}
```
**Trigger words:** "sorted", "find position", "minimum X such that...".

---

## 10. Sorting — what to know

- You rarely write a sort; you call `Arrays.sort` / `Collections.sort` (`O(n log n)`).
- Know the **idea** of two: **Merge sort** (split in half, sort each, merge) and
  **Quick sort** (pick a pivot, put smaller left / bigger right, recurse).
- **Custom order** with a comparator:
```java
List<int[]> intervals = ...;
intervals.sort((x, y) -> x[0] - y[0]);          // by first element ascending
Collections.sort(list, Comparator.reverseOrder());
people.sort(Comparator.comparingInt(p -> p.age));
```

---

## 11. Trees — the big one

A tree: one **root**, each node has children. **Binary tree** = ≤ 2 children (left/right).
**BST (Binary Search Tree):** left < node < right → searching is `O(log n)` if balanced.
```java
class TreeNode { int val; TreeNode left, right; TreeNode(int v){val=v;} }
```

**Traversals (DFS, recursive):**
```java
void inorder(TreeNode n)  { if(n==null) return; inorder(n.left);  visit(n); inorder(n.right); } // BST → sorted order
void preorder(TreeNode n) { if(n==null) return; visit(n); preorder(n.left); preorder(n.right); } // copy a tree
void postorder(TreeNode n){ if(n==null) return; postorder(n.left); postorder(n.right); visit(n); } // delete a tree
```

**Level order (BFS, uses a queue):**
```java
void levelOrder(TreeNode root) {
    if (root == null) return;
    Queue<TreeNode> q = new LinkedList<>();
    q.offer(root);
    while (!q.isEmpty()) {
        TreeNode n = q.poll();
        visit(n);
        if (n.left  != null) q.offer(n.left);
        if (n.right != null) q.offer(n.right);
    }
}
```

**Depth of a tree (recursion):**
```java
int depth(TreeNode n) { return n == null ? 0 : 1 + Math.max(depth(n.left), depth(n.right)); }
```

---

## 12. Heap / PriorityQueue — pattern

A heap always gives you the **smallest (or largest) item** quickly. Great for "top K",
"k largest", "merge sorted lists", "running median".
```java
// Kth largest element: keep a min-heap of size k
int kthLargest(int[] nums, int k) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();  // min-heap
    for (int x : nums) {
        pq.offer(x);
        if (pq.size() > k) pq.poll();   // drop the smallest, keep top k
    }
    return pq.peek();                   // smallest of the top k = kth largest
}
```

---

## 13. Graphs — BFS & DFS

A graph = nodes + edges (connections). Stored as an **adjacency list**:
`Map<Integer, List<Integer>>` or `List<List<Integer>>`.

```java
// BFS — shortest path in unweighted graph / level by level
void bfs(int start, List<List<Integer>> adj) {
    boolean[] seen = new boolean[adj.size()];
    Queue<Integer> q = new LinkedList<>();
    q.offer(start); seen[start] = true;
    while (!q.isEmpty()) {
        int node = q.poll();
        for (int next : adj.get(node)) {
            if (!seen[next]) { seen[next] = true; q.offer(next); }
        }
    }
}

// DFS — explore deep first (recursion). Good for "is it connected", cycles, islands.
void dfs(int node, List<List<Integer>> adj, boolean[] seen) {
    seen[node] = true;
    for (int next : adj.get(node)) if (!seen[next]) dfs(next, adj, seen);
}
```
**Grid problems** ("number of islands") = a graph where neighbors are up/down/left/right.
Always keep a `seen`/`visited` set to avoid infinite loops.

---

## 14. Dynamic Programming (DP) — gentle intro

**DP = recursion + remembering answers** so you don't recompute. Two signs you need DP:
"count the number of ways" or "find the min/max" over choices.

```java
// Fibonacci: naive recursion is O(2^n). With memo it's O(n).
int fib(int n, int[] memo) {
    if (n <= 1) return n;
    if (memo[n] != 0) return memo[n];          // already solved → reuse
    return memo[n] = fib(n-1, memo) + fib(n-2, memo);
}

// Bottom-up (tabulation): build small answers up to n
int fibBottomUp(int n) {
    if (n <= 1) return n;
    int[] dp = new int[n+1];
    dp[1] = 1;
    for (int i = 2; i <= n; i++) dp[i] = dp[i-1] + dp[i-2];
    return dp[n];
}
```
Steps to solve a DP: **(1)** define what `dp[i]` means, **(2)** find the recurrence
(how `dp[i]` uses smaller answers), **(3)** set base cases, **(4)** decide order to fill.

---

## 15. Backtracking — pattern

**Backtracking = try a choice, recurse, then UNDO the choice and try the next one.**
It explores *all* possibilities by building a partial answer step by step. Use it for
"generate **all** combinations / permutations / subsets", "solve a maze / Sudoku / N-Queens".

The skeleton is always the same:
```java
void backtrack(State current, Result result) {
    if (isComplete(current)) { result.add(copyOf(current)); return; }  // found one
    for (Choice choice : choices(current)) {
        apply(choice, current);          // 1. choose
        backtrack(current, result);      // 2. explore (recurse)
        undo(choice, current);           // 3. UN-choose (this is the "back" in backtracking)
    }
}
```

**Subsets** of `[1,2,3]` → `[], [1], [1,2], [1,2,3], [1,3], [2], [2,3], [3]`:
```java
List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    backtrack(nums, 0, new ArrayList<>(), res);
    return res;
}
void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> res) {
    res.add(new ArrayList<>(path));            // every node is a valid subset
    for (int i = start; i < nums.length; i++) {
        path.add(nums[i]);                     // choose
        backtrack(nums, i + 1, path, res);     // explore (i+1 → no reuse)
        path.remove(path.size() - 1);          // un-choose
    }
}
```

**Permutations** of `[1,2,3]` (order matters, use a `used[]` flag):
```java
void permute(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
    if (path.size() == nums.length) { res.add(new ArrayList<>(path)); return; }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        used[i] = true;  path.add(nums[i]);          // choose
        permute(nums, used, path, res);              // explore
        used[i] = false; path.remove(path.size()-1); // un-choose
    }
}
```
Cost is high (subsets `O(2ⁿ)`, permutations `O(n!)`) — that's expected; you're listing
*everything*. **Prune** early (skip choices that can't work) to go faster.

> Backtracking vs DP: both explore choices. Backtracking **lists all answers**;
> DP **counts or optimizes** and reuses overlapping sub-answers.

---

## 16. Trie (prefix tree) — pattern

A **Trie** stores strings by their letters along a path from the root. Great for
"autocomplete", "does any word start with this prefix?", "dictionary / spell-check".
Lookup is `O(length of word)` — independent of how many words you stored.

```
insert "cat","car","dog":
        root
       /    \
      c      d
      |      |
      a      o
     / \     |
    t   r    g     (nodes marked * are end-of-word)
    *   *    *
```

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];   // one slot per lowercase letter
    boolean isWord;                           // true if a word ends here
}
class Trie {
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

    private TrieNode walk(String s) {                 // follow the path, or null if it breaks
        TrieNode node = root;
        for (char c : s.toCharArray()) {
            node = node.children[c - 'a'];
            if (node == null) return null;
        }
        return node;
    }
}
```
**Why not a HashSet?** A set answers "is this *exact* word present?" fast too — but it
**can't** answer "is there any word with this *prefix*?" without scanning everything.
The trie shares prefixes, so prefix queries are cheap.

---

## 17. Union-Find (Disjoint Set Union, DSU) — pattern

**Union-Find groups items into sets and answers "are these two in the same group?" fast.**
Use it for "count connected components", "detect a cycle in an undirected graph",
"are these two accounts/people connected?", "Kruskal's minimum spanning tree".

Two operations: **find(x)** = which group is x in (its root), **union(a,b)** = merge two groups.
```java
class UnionFind {
    private final int[] parent, rank;
    private int count;                       // number of separate groups

    UnionFind(int n) {
        parent = new int[n];
        rank   = new int[n];
        count  = n;                          // everyone starts in their own group
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    int find(int x) {                        // root of x's group, with path compression
        if (parent[x] != x) parent[x] = find(parent[x]);   // flatten the tree as we go
        return parent[x];
    }

    void union(int a, int b) {
        int ra = find(a), rb = find(b);
        if (ra == rb) return;                // already together
        if (rank[ra] < rank[rb]) { int t = ra; ra = rb; rb = t; }  // attach smaller under bigger
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) rank[ra]++;
        count--;                             // two groups became one
    }

    boolean connected(int a, int b) { return find(a) == find(b); }
    int groups() { return count; }
}
```
With **path compression + union by rank**, each operation is ~`O(1)` (technically the
inverse-Ackermann function α(n), which is < 5 for any real input).

**Example — count connected components of a graph with `n` nodes and some edges:**
```java
UnionFind uf = new UnionFind(n);
for (int[] e : edges) uf.union(e[0], e[1]);
int components = uf.groups();
```

> When BFS/DFS vs Union-Find? Use Union-Find when edges arrive **incrementally** and you
> keep asking "connected yet?". Use BFS/DFS when you have the whole graph and want paths/levels.

---

## 18. How to attack ANY interview problem (script)

1. **Repeat** the problem back; ask about edge cases (empty? duplicates? negatives? size?).
2. **Examples** — write one small input/output by hand.
3. **Brute force first** — say the obvious `O(n²)` solution out loud. Always have *something*.
4. **Optimize** — ask: *can a HashMap / two pointers / sorting / sliding window help?*
5. **Code** it cleanly; talk while you type.
6. **Test** — run through your example, then edge cases.
7. **State complexity** — time and space.

> If stuck: try sorting the input, or using a HashMap, or drawing the example on paper.

---

## 19. Pattern → trigger words (memorize this table)

| If the problem says... | Reach for |
|------------------------|-----------|
| "sorted array", "pair", "palindrome" | **Two pointers** |
| "substring / subarray", "window", "consecutive" | **Sliding window** |
| "seen before?", "count", "duplicate", "two sum" | **HashMap / HashSet** |
| "matching brackets", "undo", "nearest previous" | **Stack** |
| "level by level", "shortest path (unweighted)" | **BFS / Queue** |
| "all paths", "islands", "connected", "cycle" | **DFS / graph** |
| "top K", "k largest/smallest", "median" | **Heap (PriorityQueue)** |
| "sorted" + "find / position / min X such that" | **Binary search** |
| "number of ways", "min/max with choices" | **Dynamic programming** |
| "tree", "BST", "depth", "traversal" | **Recursion / DFS / BFS** |
| "all combinations / permutations / subsets", "generate every", "maze / Sudoku / N-Queens" | **Backtracking** |
| "prefix", "autocomplete", "starts with", "dictionary of words" | **Trie** |
| "connected components", "are X and Y connected", "merge groups", "cycle (undirected)" | **Union-Find (DSU)** |

---

### One-line reminders
- State **time AND space** for every solution.
- `mid = lo + (hi - lo) / 2` (avoid overflow).
- Strings: build with **StringBuilder**, not `+`.
- Always handle **empty input / null**.
- A HashMap turns "check all pairs" `O(n²)` into `O(n)`.
- Trees & graphs ≈ recursion (DFS) or a queue (BFS).
