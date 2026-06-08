# DSA Practice — Learn from Zero (for Interviews)

This repo teaches **Data Structures & Algorithms** in very simple language, with
runnable Java. No prior knowledge needed. Built for coding interview prep.

## Files in this repo

| File | What it is |
|------|------------|
| [CHEATSHEET.md](CHEATSHEET.md) | The full cheat sheet — Big-O, every data structure & pattern explained simply with Java. **Start here.** |
| [QUESTIONS.md](QUESTIONS.md) | 24 practice problems (easy → hard) with answers, + spoken-theory Q&A. |
| [DsaExamples.java](src/main/java/org/example/DsaExamples.java) | Runnable Java — see every core pattern print its output. |

## How to study (suggested order)
1. Read **CHEATSHEET.md** top to bottom (~30 min). Don't memorize — understand the *pattern → trigger words* table at the end.
2. Run **DsaExamples.java** and match each printed line to the code that made it.
3. Do **QUESTIONS.md** — solve each yourself *before* opening "Show Answer".
4. Re-read section 15 ("How to attack ANY problem") right before an interview.

## How to run the examples
Requires Java 17+ (project targets Java 21).

```bash
# compile
javac -d out src/main/java/org/example/DsaExamples.java
# run
java -cp out org.example.DsaExamples
```

Or just open the project in IntelliJ and run `DsaExamples.main`.

## The patterns that cover most interviews
Two pointers · Sliding window · HashMap/HashSet · Stack/Queue · Linked list ·
Recursion · Binary search · Trees (DFS/BFS) · Heap · Dynamic programming ·
Backtracking · Trie · Union-Find.

> If you learn to recognize *which pattern* a question wants, you've won half the battle.
> The trigger-word table at the bottom of CHEATSHEET.md is the most important thing here.
