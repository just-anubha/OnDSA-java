# 🚀 DSA Sprint: Striver's A2Z Sheet (Java)

> **Dec 9 to Dec 13, 2026** · 5 problems a day · all ⭐⭐⭐ classics included

![Language](https://img.shields.io/badge/language-Java-orange)
![Sheet](https://img.shields.io/badge/Striver%20A2Z-158%2F495%20at%20start-blue)
![Target](https://img.shields.io/badge/target-all%20E%2FM%20by%20Jan%2015-green)

## 📌 Contents

- [Goal](#-goal)
- [Rules](#-rules)
- [Day 1: Binary Search on Answers](#-day-1--wed-dec-9--binary-search-on-answers)
- [Day 2: Strings + Pow](#-day-2--thu-dec-10--strings--pow)
- [Day 3: Recursion, implementation + subsequences](#-day-3--fri-dec-11--recursion-implementation--subsequences)
- [Day 4: Subsets and Combinations](#-day-4--sat-dec-12--subsets-and-combinations)
- [Day 5: Backtracking classics](#-day-5--sun-dec-13--backtracking-classics)
- [Deferred and parked](#-deferred-and-parked)
- [Progress tracker](#-progress-tracker)
- [Re-solve log](#-re-solve-log)
- [Up next](#-up-next)

---

## 🎯 Goal

| | |
|---|---|
| **Start (Nov 30; plan starts Dec 9)** | 158 / 495 (Easy 60/84, Medium 83/287, Hard 8/109) |
| **Daily target** | Exactly 5 problems, in sheet order |
| **By Dec 13** | Every ⭐⭐⭐ classic from Binary Search, Strings and Recursion done |
| **Sheet count after Dec 13** | About 182 / 495 (Permutations is not on the sheet, so it adds nothing to the count) |
| **Big goal** | **Jan 15**: every easy and medium problem on the sheet done, at about 6 a day from Dec 9. Jan 9 is a birthday, so no DSA. Hards come after |

**Importance key:** ⭐⭐⭐ must-know classic (solve it, then re-solve it cold) · ⭐⭐ should-know · ⭐ nice-to-have

---

## 📜 Rules

1. **Timebox:** 40 minutes per problem (⭐⭐⭐ hards get 60). Still stuck? Read the hint or solution, then **re-solve it from scratch the next day**.
2. **Own logic first.** Write your own attempt before looking at any hint.
3. **Pattern line:** after each problem, write one line in your notes: `Problem -> pattern used`.
4. **Missed a day?** Don't double up. Shift everything down by one day.
5. **Evening check (2 min):** tick the boxes and update the [progress tracker](#-progress-tracker).

---

## 📅 Day 1 · Wed, Dec 9 · Binary Search on Answers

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

## 📅 Day 2 · Thu, Dec 10 · Strings + Pow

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

## 📅 Day 3 · Fri, Dec 11 · Recursion: implementation + subsequences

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

## 📅 Day 4 · Sat, Dec 12 · Subsets and Combinations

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

## 📅 Day 5 · Sun, Dec 13 · Backtracking classics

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

### Parked hards (January pass, not before Jan 16)

| Topic | Problems |
|---|---|
| Binary Search | Kth Element of 2 Sorted Arrays, Minimize Max Distance to Gas Station, Matrix Median |
| Recursion | Palindrome Partitioning, N Queen, Rat in a Maze, M Coloring Problem, Sudoku Solver, Expression Add Operators |

> 💡 Do **N Queen** and **Palindrome Partitioning** first in January. They're the most useful of the parked ones.

---

## 📊 Progress tracker

| Day | Date | Planned | Done | ⭐⭐⭐ solved | Stuck on | Hints used |
|---|---|---|---|---|---|---|
| 1 | Dec 9 | 5 | | /1 | | |
| 2 | Dec 10 | 5 | | /1 | | |
| 3 | Dec 11 | 5 | | /1 | | |
| 4 | Dec 12 | 5 | | /3 | | |
| 5 | Dec 13 | 5 | | /3 | | |

**⭐⭐⭐ classics this week (9):** Median of 2 Sorted Arrays · Longest Palindromic Substring · Generate Parentheses · Combination Sum II · Subsets I · Subsets II · Permutations · Word Search · Valid Parentheses

---

## 🔁 Re-solve log

Problems where I needed a hint. Re-solve each from scratch the next day.

| Problem | Date stuck | Re-solved on |
|---|---|---|
| | | |

---

## ⏭ Up next

**Mon, Dec 14: Linked List I (Fundamentals)**
Introduction to Singly LinkedList · Traversal in Linked List · Deletion in Linked List · Insertion in Linked List · Deletion of the head of LL

Linked List is a 49-problem block with many ⭐⭐⭐ classics (see `INTERVIEW_CLASSICS.md`). The plan is to finish its easy/medium problems by about Dec 20.

<!---LeetCode Topics Start-->
# LeetCode Topics
## Array
| Problem Name | Difficulty |
| ------- | ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/just-anubha/OnDSA-java/tree/main/0004-median-of-two-sorted-arrays/) | Hard |
| [0014-longest-common-prefix](https://github.com/just-anubha/OnDSA-java/tree/main/0014-longest-common-prefix/) | Easy |
| [0039-combination-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0039-combination-sum/) | Medium |
| [0040-combination-sum-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0040-combination-sum-ii/) | Medium |
| [0078-subsets](https://github.com/just-anubha/OnDSA-java/tree/main/0078-subsets/) | Medium |
| [0090-subsets-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0090-subsets-ii/) | Medium |
| [0136-single-number](https://github.com/just-anubha/OnDSA-java/tree/main/0136-single-number/) | Easy |
| [0410-split-array-largest-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0410-split-array-largest-sum/) | Hard |
| [0496-next-greater-element-i](https://github.com/just-anubha/OnDSA-java/tree/main/0496-next-greater-element-i/) | Easy |
## Binary Search
| Problem Name | Difficulty |
| ------- | ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/just-anubha/OnDSA-java/tree/main/0004-median-of-two-sorted-arrays/) | Hard |
| [0410-split-array-largest-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0410-split-array-largest-sum/) | Hard |
## Divide and Conquer
| Problem Name | Difficulty |
| ------- | ------- |
| [0004-median-of-two-sorted-arrays](https://github.com/just-anubha/OnDSA-java/tree/main/0004-median-of-two-sorted-arrays/) | Hard |
| [0148-sort-list](https://github.com/just-anubha/OnDSA-java/tree/main/0148-sort-list/) | Medium |
| [0191-number-of-1-bits](https://github.com/just-anubha/OnDSA-java/tree/main/0191-number-of-1-bits/) | Easy |
## Dynamic Programming
| Problem Name | Difficulty |
| ------- | ------- |
| [0005-longest-palindromic-substring](https://github.com/just-anubha/OnDSA-java/tree/main/0005-longest-palindromic-substring/) | Medium |
| [0022-generate-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/0022-generate-parentheses/) | Medium |
| [0410-split-array-largest-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0410-split-array-largest-sum/) | Hard |
## Greedy
| Problem Name | Difficulty |
| ------- | ------- |
| [0402-remove-k-digits](https://github.com/just-anubha/OnDSA-java/tree/main/0402-remove-k-digits/) | Medium |
| [0410-split-array-largest-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0410-split-array-largest-sum/) | Hard |
## Prefix Sum
| Problem Name | Difficulty |
| ------- | ------- |
| [0410-split-array-largest-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0410-split-array-largest-sum/) | Hard |
## String
| Problem Name | Difficulty |
| ------- | ------- |
| [0005-longest-palindromic-substring](https://github.com/just-anubha/OnDSA-java/tree/main/0005-longest-palindromic-substring/) | Medium |
| [0008-string-to-integer-atoi](https://github.com/just-anubha/OnDSA-java/tree/main/0008-string-to-integer-atoi/) | Medium |
| [0013-roman-to-integer](https://github.com/just-anubha/OnDSA-java/tree/main/0013-roman-to-integer/) | Easy |
| [0014-longest-common-prefix](https://github.com/just-anubha/OnDSA-java/tree/main/0014-longest-common-prefix/) | Easy |
| [0017-letter-combinations-of-a-phone-number](https://github.com/just-anubha/OnDSA-java/tree/main/0017-letter-combinations-of-a-phone-number/) | Medium |
| [0022-generate-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/0022-generate-parentheses/) | Medium |
| [0242-valid-anagram](https://github.com/just-anubha/OnDSA-java/tree/main/0242-valid-anagram/) | Easy |
| [0402-remove-k-digits](https://github.com/just-anubha/OnDSA-java/tree/main/0402-remove-k-digits/) | Medium |
| [1021-remove-outermost-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/1021-remove-outermost-parentheses/) | Easy |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/1614-maximum-nesting-depth-of-the-parentheses/) | Easy |
| [1781-sum-of-beauty-of-all-substrings](https://github.com/just-anubha/OnDSA-java/tree/main/1781-sum-of-beauty-of-all-substrings/) | Medium |
## Trie
| Problem Name | Difficulty |
| ------- | ------- |
| [0014-longest-common-prefix](https://github.com/just-anubha/OnDSA-java/tree/main/0014-longest-common-prefix/) | Easy |
## Hash Table
| Problem Name | Difficulty |
| ------- | ------- |
| [0013-roman-to-integer](https://github.com/just-anubha/OnDSA-java/tree/main/0013-roman-to-integer/) | Easy |
| [0017-letter-combinations-of-a-phone-number](https://github.com/just-anubha/OnDSA-java/tree/main/0017-letter-combinations-of-a-phone-number/) | Medium |
| [0141-linked-list-cycle](https://github.com/just-anubha/OnDSA-java/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0160-intersection-of-two-linked-lists](https://github.com/just-anubha/OnDSA-java/tree/main/0160-intersection-of-two-linked-lists/) | Easy |
| [0242-valid-anagram](https://github.com/just-anubha/OnDSA-java/tree/main/0242-valid-anagram/) | Easy |
| [0496-next-greater-element-i](https://github.com/just-anubha/OnDSA-java/tree/main/0496-next-greater-element-i/) | Easy |
| [1781-sum-of-beauty-of-all-substrings](https://github.com/just-anubha/OnDSA-java/tree/main/1781-sum-of-beauty-of-all-substrings/) | Medium |
## Sorting
| Problem Name | Difficulty |
| ------- | ------- |
| [0148-sort-list](https://github.com/just-anubha/OnDSA-java/tree/main/0148-sort-list/) | Medium |
| [0242-valid-anagram](https://github.com/just-anubha/OnDSA-java/tree/main/0242-valid-anagram/) | Easy |
## Two Pointers
| Problem Name | Difficulty |
| ------- | ------- |
| [0005-longest-palindromic-substring](https://github.com/just-anubha/OnDSA-java/tree/main/0005-longest-palindromic-substring/) | Medium |
| [0019-remove-nth-node-from-end-of-list](https://github.com/just-anubha/OnDSA-java/tree/main/0019-remove-nth-node-from-end-of-list/) | Medium |
| [0061-rotate-list](https://github.com/just-anubha/OnDSA-java/tree/main/0061-rotate-list/) | Medium |
| [0141-linked-list-cycle](https://github.com/just-anubha/OnDSA-java/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0148-sort-list](https://github.com/just-anubha/OnDSA-java/tree/main/0148-sort-list/) | Medium |
| [0160-intersection-of-two-linked-lists](https://github.com/just-anubha/OnDSA-java/tree/main/0160-intersection-of-two-linked-lists/) | Easy |
| [0234-palindrome-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0234-palindrome-linked-list/) | Easy |
| [0876-middle-of-the-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0876-middle-of-the-linked-list/) | Easy |
| [2095-delete-the-middle-node-of-a-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/2095-delete-the-middle-node-of-a-linked-list/) | Medium |
## Manacher
| Problem Name | Difficulty |
| ------- | ------- |
| [0005-longest-palindromic-substring](https://github.com/just-anubha/OnDSA-java/tree/main/0005-longest-palindromic-substring/) | Medium |
## Stack
| Problem Name | Difficulty |
| ------- | ------- |
| [0225-implement-stack-using-queues](https://github.com/just-anubha/OnDSA-java/tree/main/0225-implement-stack-using-queues/) | Easy |
| [0232-implement-queue-using-stacks](https://github.com/just-anubha/OnDSA-java/tree/main/0232-implement-queue-using-stacks/) | Easy |
| [0234-palindrome-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0234-palindrome-linked-list/) | Easy |
| [0402-remove-k-digits](https://github.com/just-anubha/OnDSA-java/tree/main/0402-remove-k-digits/) | Medium |
| [0496-next-greater-element-i](https://github.com/just-anubha/OnDSA-java/tree/main/0496-next-greater-element-i/) | Easy |
| [1021-remove-outermost-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/1021-remove-outermost-parentheses/) | Easy |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/1614-maximum-nesting-depth-of-the-parentheses/) | Easy |
## Bracket Sequences
| Problem Name | Difficulty |
| ------- | ------- |
| [0022-generate-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/0022-generate-parentheses/) | Medium |
| [1021-remove-outermost-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/1021-remove-outermost-parentheses/) | Easy |
| [1614-maximum-nesting-depth-of-the-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/1614-maximum-nesting-depth-of-the-parentheses/) | Easy |
## Math
| Problem Name | Difficulty |
| ------- | ------- |
| [0002-add-two-numbers](https://github.com/just-anubha/OnDSA-java/tree/main/0002-add-two-numbers/) | Medium |
| [0013-roman-to-integer](https://github.com/just-anubha/OnDSA-java/tree/main/0013-roman-to-integer/) | Easy |
| [0029-divide-two-integers](https://github.com/just-anubha/OnDSA-java/tree/main/0029-divide-two-integers/) | Medium |
| [0050-powx-n](https://github.com/just-anubha/OnDSA-java/tree/main/0050-powx-n/) | Medium |
| [0231-power-of-two](https://github.com/just-anubha/OnDSA-java/tree/main/0231-power-of-two/) | Easy |
## Counting
| Problem Name | Difficulty |
| ------- | ------- |
| [1781-sum-of-beauty-of-all-substrings](https://github.com/just-anubha/OnDSA-java/tree/main/1781-sum-of-beauty-of-all-substrings/) | Medium |
## Recursion
| Problem Name | Difficulty |
| ------- | ------- |
| [0002-add-two-numbers](https://github.com/just-anubha/OnDSA-java/tree/main/0002-add-two-numbers/) | Medium |
| [0021-merge-two-sorted-lists](https://github.com/just-anubha/OnDSA-java/tree/main/0021-merge-two-sorted-lists/) | Easy |
| [0025-reverse-nodes-in-k-group](https://github.com/just-anubha/OnDSA-java/tree/main/0025-reverse-nodes-in-k-group/) | Hard |
| [0050-powx-n](https://github.com/just-anubha/OnDSA-java/tree/main/0050-powx-n/) | Medium |
| [0206-reverse-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0206-reverse-linked-list/) | Easy |
| [0231-power-of-two](https://github.com/just-anubha/OnDSA-java/tree/main/0231-power-of-two/) | Easy |
| [0234-palindrome-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0234-palindrome-linked-list/) | Easy |
## Backtracking
| Problem Name | Difficulty |
| ------- | ------- |
| [0017-letter-combinations-of-a-phone-number](https://github.com/just-anubha/OnDSA-java/tree/main/0017-letter-combinations-of-a-phone-number/) | Medium |
| [0022-generate-parentheses](https://github.com/just-anubha/OnDSA-java/tree/main/0022-generate-parentheses/) | Medium |
| [0039-combination-sum](https://github.com/just-anubha/OnDSA-java/tree/main/0039-combination-sum/) | Medium |
| [0040-combination-sum-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0040-combination-sum-ii/) | Medium |
| [0078-subsets](https://github.com/just-anubha/OnDSA-java/tree/main/0078-subsets/) | Medium |
| [0090-subsets-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0090-subsets-ii/) | Medium |
## Bit Manipulation
| Problem Name | Difficulty |
| ------- | ------- |
| [0029-divide-two-integers](https://github.com/just-anubha/OnDSA-java/tree/main/0029-divide-two-integers/) | Medium |
| [0078-subsets](https://github.com/just-anubha/OnDSA-java/tree/main/0078-subsets/) | Medium |
| [0090-subsets-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0090-subsets-ii/) | Medium |
| [0136-single-number](https://github.com/just-anubha/OnDSA-java/tree/main/0136-single-number/) | Easy |
| [0191-number-of-1-bits](https://github.com/just-anubha/OnDSA-java/tree/main/0191-number-of-1-bits/) | Easy |
| [0231-power-of-two](https://github.com/just-anubha/OnDSA-java/tree/main/0231-power-of-two/) | Easy |
| [2220-minimum-bit-flips-to-convert-number](https://github.com/just-anubha/OnDSA-java/tree/main/2220-minimum-bit-flips-to-convert-number/) | Easy |
## Linked List
| Problem Name | Difficulty |
| ------- | ------- |
| [0002-add-two-numbers](https://github.com/just-anubha/OnDSA-java/tree/main/0002-add-two-numbers/) | Medium |
| [0019-remove-nth-node-from-end-of-list](https://github.com/just-anubha/OnDSA-java/tree/main/0019-remove-nth-node-from-end-of-list/) | Medium |
| [0021-merge-two-sorted-lists](https://github.com/just-anubha/OnDSA-java/tree/main/0021-merge-two-sorted-lists/) | Easy |
| [0025-reverse-nodes-in-k-group](https://github.com/just-anubha/OnDSA-java/tree/main/0025-reverse-nodes-in-k-group/) | Hard |
| [0061-rotate-list](https://github.com/just-anubha/OnDSA-java/tree/main/0061-rotate-list/) | Medium |
| [0141-linked-list-cycle](https://github.com/just-anubha/OnDSA-java/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0142-linked-list-cycle-ii/) | Medium |
| [0148-sort-list](https://github.com/just-anubha/OnDSA-java/tree/main/0148-sort-list/) | Medium |
| [0160-intersection-of-two-linked-lists](https://github.com/just-anubha/OnDSA-java/tree/main/0160-intersection-of-two-linked-lists/) | Easy |
| [0206-reverse-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0206-reverse-linked-list/) | Easy |
| [0234-palindrome-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0234-palindrome-linked-list/) | Easy |
| [0328-odd-even-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0328-odd-even-linked-list/) | Medium |
| [0876-middle-of-the-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/0876-middle-of-the-linked-list/) | Easy |
| [2095-delete-the-middle-node-of-a-linked-list](https://github.com/just-anubha/OnDSA-java/tree/main/2095-delete-the-middle-node-of-a-linked-list/) | Medium |
## Floyd's Cycle Finding Algorithm
| Problem Name | Difficulty |
| ------- | ------- |
| [0141-linked-list-cycle](https://github.com/just-anubha/OnDSA-java/tree/main/0141-linked-list-cycle/) | Easy |
| [0142-linked-list-cycle-ii](https://github.com/just-anubha/OnDSA-java/tree/main/0142-linked-list-cycle-ii/) | Medium |
## Merge Sort
| Problem Name | Difficulty |
| ------- | ------- |
| [0148-sort-list](https://github.com/just-anubha/OnDSA-java/tree/main/0148-sort-list/) | Medium |
## Design
| Problem Name | Difficulty |
| ------- | ------- |
| [0225-implement-stack-using-queues](https://github.com/just-anubha/OnDSA-java/tree/main/0225-implement-stack-using-queues/) | Easy |
| [0232-implement-queue-using-stacks](https://github.com/just-anubha/OnDSA-java/tree/main/0232-implement-queue-using-stacks/) | Easy |
## Queue
| Problem Name | Difficulty |
| ------- | ------- |
| [0225-implement-stack-using-queues](https://github.com/just-anubha/OnDSA-java/tree/main/0225-implement-stack-using-queues/) | Easy |
| [0232-implement-queue-using-stacks](https://github.com/just-anubha/OnDSA-java/tree/main/0232-implement-queue-using-stacks/) | Easy |
## Monotonic Stack
| Problem Name | Difficulty |
| ------- | ------- |
| [0402-remove-k-digits](https://github.com/just-anubha/OnDSA-java/tree/main/0402-remove-k-digits/) | Medium |
| [0496-next-greater-element-i](https://github.com/just-anubha/OnDSA-java/tree/main/0496-next-greater-element-i/) | Easy |
<!---LeetCode Topics End-->