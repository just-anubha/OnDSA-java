# 🚀 DSA Sprint: Striver's A2Z Sheet (Java)

> **Dec 4 to Dec 8, 2026** · 5 problems a day · all ⭐⭐⭐ classics included

![Language](https://img.shields.io/badge/language-Java-orange)
![Sheet](https://img.shields.io/badge/Striver%20A2Z-158%2F495%20at%20start-blue)
![Target](https://img.shields.io/badge/target-core%20E%2FM%20by%20Jan%2011-green)

## 📌 Contents

- [Goal](#-goal)
- [Rules](#-rules)
- [Day 1: Binary Search on Answers](#-day-1--fri-dec-4--binary-search-on-answers)
- [Day 2: Strings + Pow](#-day-2--sat-dec-5--strings--pow)
- [Day 3: Recursion, implementation + subsequences](#-day-3--sun-dec-6--recursion-implementation--subsequences)
- [Day 4: Subsets and Combinations](#-day-4--mon-dec-7--subsets-and-combinations)
- [Day 5: Backtracking classics](#-day-5--tue-dec-8--backtracking-classics)
- [Deferred and parked](#-deferred-and-parked)
- [Progress tracker](#-progress-tracker)
- [Re-solve log](#-re-solve-log)
- [Up next](#-up-next)

---

## 🎯 Goal

| | |
|---|---|
| **Start (Nov 30, shifted start Dec 4)** | 158 / 495 (Easy 60/84, Medium 83/287, Hard 8/109) |
| **Daily target** | Exactly 5 problems, in sheet order |
| **By Dec 8** | Every ⭐⭐⭐ classic from Binary Search, Strings and Recursion done |
| **Sheet count after Dec 8** | About 182 / 495 (Permutations is not on the sheet, so it adds nothing to the count) |
| **Big goal** | All core easy/medium done by **Jan 11** (shifted 3 days from Jan 8). Jan 9 is a birthday, so no DSA |

**Importance key:** ⭐⭐⭐ must-know classic (solve it, then re-solve it cold) · ⭐⭐ should-know · ⭐ nice-to-have

---

## 📜 Rules

1. **Timebox:** 40 minutes per problem (⭐⭐⭐ hards get 60). Still stuck? Read the hint or solution, then **re-solve it from scratch the next day**.
2. **Own logic first.** Write your own attempt before looking at any hint.
3. **Pattern line:** after each problem, write one line in your notes: `Problem -> pattern used`.
4. **Missed a day?** Don't double up. Shift everything down by one day.
5. **Evening check (2 min):** tick the boxes and update the [progress tracker](#-progress-tracker).

---

## 📅 Day 1 · Fri, Dec 4 · Binary Search on Answers

**Pattern of the day:** binary search on the answer. Pick a value, check if it's feasible, then shrink the range.

- [ ] ⭐ **Kth Missing Positive Number**
  - *Think:* What does `arr[i] - (i+1)` tell you?
- [ ] ⭐⭐ **Aggressive Cows**
  - *Think:* What are the smallest and largest possible answers?
- [ ] ⭐⭐ **Book Allocation Problem**
  - *Think:* How do you check whether a given maximum is feasible?
- [ ] ⭐⭐ **Painter's Partition**
  - *Think:* How is this like Book Allocation?
- [ ] ⭐⭐⭐ **Median of 2 Sorted Arrays**
  - *Think:* You're binary searching on a *partition*, not a value. What must be true about the 4 border elements?

> ⏱ **Budget:** give Median a full hour. It's a hard, and it's the most-asked problem of the week.

**Pattern notes:**
-

---

## 📅 Day 2 · Sat, Dec 5 · Strings + Pow

- [ ] ⭐ **Remove Outermost Parentheses**
  - *Think:* What does a depth counter tell you?
- [ ] ⭐ **Maximum Nesting Depth of the Parentheses**
  - *Think:* Do you even need a stack?
- [ ] ⭐⭐ **String to Integer (atoi)**
  - *Think:* List the edge cases first: spaces, sign, overflow.
- [ ] ⭐⭐⭐ **Longest Palindromic Substring**
  - *Think:* What is the center of a palindrome? How many centers are there?
- [ ] ⭐⭐ **Pow(x, n)**
  - *Think:* How does halving the exponent help? What about negative `n`?

**Pattern notes:**
-

---

## 📅 Day 3 · Sun, Dec 6 · Recursion: implementation + subsequences

> 🎥 Watch **"Learn All Patterns of Subsequences (Theory)"** first. It doesn't count toward the 5.

- [ ] ⭐⭐⭐ **Generate Parentheses**
  - *Think:* What decides whether you can add `(` or `)`?
- [ ] ⭐⭐ **Power Set**
  - *Think:* At each element: take it or skip it?
- [ ] ⭐ **Count Good Numbers**
  - *Think:* Count the even and odd positions separately. How do you compute the power fast?
- [ ] ⭐ **Reverse a Stack**
  - *Think:* What do you do with the top element before you insert it back?
- [ ] ⭐⭐ **Check if there exists a subsequence with sum K**
  - *Think:* When can you stop early?

**Pattern notes:**
-

---

## 📅 Day 4 · Mon, Dec 7 · Subsets and Combinations

- [ ] ⭐⭐ **Count all subsequences with sum K**
  - *Think:* How is this different from the problem on Day 3?
- [ ] ⭐ **Generate Binary Strings Without Consecutive 1s**
  - *Think:* What does the previous character allow?
- [ ] ⭐⭐⭐ **Combination Sum II**
  - *Think:* How do you skip duplicates at the same level?
- [ ] ⭐⭐⭐ **Subsets I**
  - *Think:* Compare with Power Set.
- [ ] ⭐⭐⭐ **Subsets II**
  - *Think:* Same duplicate-skipping idea as Combination Sum II.

**Pattern notes:**
-

---

## 📅 Day 5 · Tue, Dec 8 · Backtracking classics

- [ ] ⭐⭐ **Combination Sum III**
  - *Think:* How do you cap both the size and the sum?
- [ ] ⭐⭐ **Letter Combinations of a Phone Number**
  - *Think:* One recursion level per digit.
- [ ] ⭐⭐⭐ **Permutations** *(LeetCode 46, not in the sheet screenshots)*
  - *Think:* Two ways: a `used[]` array, or swapping in place. Try both.
- [ ] ⭐⭐⭐ **Word Search** *(LeetCode 79, a parked hard from the sheet)*
  - *Think:* What do you mark, and when do you unmark?
- [ ] ⭐⭐⭐ **Valid Parentheses** *(LeetCode 20, from the Stack section)*
  - *Think:* Warm-up. What does the stack hold at any moment?

**Pattern notes:**
-

✅ **Recursion easy/medium is done after Day 5** (apart from the deferred list below). Combination Sum I was already ticked.

---

## 🗂 Deferred and parked

### Deferred (low value, moved to the January buffer)

| Problem | Why |
|---|---|
| Roman to Integer | ⭐, simple mapping |
| Count Number of Substrings | ⭐, rarely asked |
| Sum of Beauty of All Substrings | ⭐, rarely asked |
| Split Array: Largest Sum | Same pattern as Painter's Partition |

### Parked hards (January pass, not before Jan 12)

| Topic | Problems |
|---|---|
| Binary Search | Kth Element of 2 Sorted Arrays, Minimize Max Distance to Gas Station, Matrix Median |
| Recursion | Palindrome Partitioning, N Queen, Rat in a Maze, M Coloring Problem, Sudoku Solver, Expression Add Operators |

> 💡 Do **N Queen** and **Palindrome Partitioning** first in January. They're the most useful of the parked ones.

---

## 📊 Progress tracker

| Day | Date | Planned | Done | ⭐⭐⭐ solved | Stuck on | Hints used |
|---|---|---|---|---|---|---|
| 1 | Dec 4 | 5 | | /1 | | |
| 2 | Dec 5 | 5 | | /1 | | |
| 3 | Dec 6 | 5 | | /1 | | |
| 4 | Dec 7 | 5 | | /3 | | |
| 5 | Dec 8 | 5 | | /3 | | |

**⭐⭐⭐ classics this week (9):** Median of 2 Sorted Arrays · Longest Palindromic Substring · Generate Parentheses · Combination Sum II · Subsets I · Subsets II · Permutations · Word Search · Valid Parentheses

---

## 🔁 Re-solve log

Problems where I needed a hint. Re-solve each from scratch the next day.

| Problem | Date stuck | Re-solved on |
|---|---|---|
| | | |

---

## ⏭ Up next

**Wed, Dec 9: Linked List I (Fundamentals)**
Introduction to Singly LinkedList · Traversal in Linked List · Deletion in Linked List · Insertion in Linked List · Deletion of the head of LL

Linked List is a 49-problem block with many ⭐⭐⭐ classics (see `INTERVIEW_CLASSICS.md`). The plan is to finish its easy/medium problems by about Dec 15.
