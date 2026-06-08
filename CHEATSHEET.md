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

## 15. How to attack ANY interview problem (script)

1. **Repeat** the problem back; ask about edge cases (empty? duplicates? negatives? size?).
2. **Examples** — write one small input/output by hand.
3. **Brute force first** — say the obvious `O(n²)` solution out loud. Always have *something*.
4. **Optimize** — ask: *can a HashMap / two pointers / sorting / sliding window help?*
5. **Code** it cleanly; talk while you type.
6. **Test** — run through your example, then edge cases.
7. **State complexity** — time and space.

> If stuck: try sorting the input, or using a HashMap, or drawing the example on paper.

---

## 16. Pattern → trigger words (memorize this table)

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

---

### One-line reminders
- State **time AND space** for every solution.
- `mid = lo + (hi - lo) / 2` (avoid overflow).
- Strings: build with **StringBuilder**, not `+`.
- Always handle **empty input / null**.
- A HashMap turns "check all pairs" `O(n²)` into `O(n)`.
- Trees & graphs ≈ recursion (DFS) or a queue (BFS).
