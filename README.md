Day 1: Mon, Dec 1: Binary Search on Answers
Done	Problem	Importance	Think about
[ ]	Kth Missing Positive Number	⭐	What does arr[i] - (i+1) tell you?
[ ]	Aggressive Cows	⭐⭐	What are the smallest and largest possible answers?
[ ]	Book Allocation Problem	⭐⭐	How do you check whether a given max is feasible?
[ ]	Painter's Partition	⭐⭐	How is this like Book Allocation?
[ ]	Median of 2 Sorted Arrays	⭐⭐⭐	You're binary searching on a partition, not a value. What must be true about the 4 border elements?

Pattern of the day: binary search on the answer (pick a value, check feasibility, shrink the range).
Budget: give the Median problem a full hour. It's a hard, and it's the most-asked problem of the week.

Day 2: Tue, Dec 2: Strings + Pow
Done	Problem	Importance	Think about
[ ]	Remove Outermost Parentheses	⭐	What does a depth counter tell you?
[ ]	Maximum Nesting Depth of the Parentheses	⭐	Do you even need a stack?
[ ]	String to Integer (atoi)	⭐⭐	List the edge cases first: spaces, sign, overflow.
[ ]	Longest Palindromic Substring	⭐⭐⭐	What is the center of a palindrome? How many centers are there?
[ ]	Pow(x, n)	⭐⭐	How does halving the exponent help? What about negative n?
Day 3: Wed, Dec 3: Recursion: implementation + subsequences

Watch "Learn All Patterns of Subsequences (Theory)" first. It doesn't count toward the 5.

Done	Problem	Importance	Think about
[ ]	Generate Parentheses	⭐⭐⭐	What decides whether you can add ( or )?
[ ]	Power Set	⭐⭐	At each element: take it or skip it?
[ ]	Count Good Numbers	⭐	Count the even and odd positions separately. How do you compute the power fast?
[ ]	Reverse a Stack	⭐	What do you do with the top element before you insert it back?
[ ]	Check if there exists a subsequence with sum K	⭐⭐	When can you stop early?
Day 4: Thu, Dec 4: Subsets and Combinations
Done	Problem	Importance	Think about
[ ]	Count all subsequences with sum K	⭐⭐	How is this different from the problem on Day 3?
[ ]	Generate Binary Strings Without Consecutive 1s	⭐	What does the previous character allow?
[ ]	Combination Sum II	⭐⭐⭐	How do you skip duplicates at the same level?
[ ]	Subsets I	⭐⭐⭐	Compare with Power Set.
[ ]	Subsets II	⭐⭐⭐	Same duplicate-skipping idea as Combination Sum II.
Day 5: Fri, Dec 5: Backtracking classics
Done	Problem	Importance	Think about
[ ]	Combination Sum III	⭐⭐	How do you cap both the size and the sum?
[ ]	Letter Combinations of a Phone Number	⭐⭐	One recursion level per digit.
[ ]	Permutations (LeetCode 46, not in your sheet screenshots)	⭐⭐⭐	Two ways: a used[] array, or swapping in place. Try both.
[ ]	Word Search (LeetCode 79, parked hard)	⭐⭐⭐	What do you mark, and when do you unmark?
[ ]	Valid Parentheses (LeetCode 20, Stack section)	⭐⭐⭐	Warm-up. What does the stack hold at any moment?
