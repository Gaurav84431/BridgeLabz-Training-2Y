STACKS, QUEUES, HASH MAPS AND HASH FUNCTIONS ASSIGNMENT

This folder contains Java solutions for all ten sample problems in the supplied assignment PDF.

STACKS AND QUEUES
1. QueueUsingStacks.java
   Queue implemented using two stacks. Enqueue is O(1) and dequeue is amortized O(1).

2. SortStackRecursively.java
   Sorts stack elements in ascending order using recursion only.

3. StockSpan.java
   Uses a monotonic stack of indices. Time complexity O(n).

4. SlidingWindowMaximum.java
   Uses a deque of indices to find the maximum in every window. Time complexity O(n).

5. CircularTour.java
   Finds a valid starting petrol pump using the running petrol balance. Time complexity O(n).

HASH MAPS AND HASH FUNCTIONS
6. ZeroSumSubarrays.java
   Uses prefix sums and a hash map to identify zero-sum subarrays. This version prints one matching range for each repeated prefix sum.

7. PairWithGivenSum.java
   Uses a hash set to find a pair with the target sum. Average time complexity O(n).

8. LongestConsecutiveSequence.java
   Uses a hash set to calculate the longest consecutive sequence. Average time complexity O(n).

9. CustomHashMap.java
   Implements insertion/update, retrieval, deletion, collision handling through separate chaining, and resizing.

10. TwoSum.java
    Uses a hash map to return two indices whose values add to the target. Average time complexity O(n).

COMPILE AND RUN
Open Git Bash or terminal in this folder.

Compile all programs:
javac *.java

Run any program:
java QueueUsingStacks
java SortStackRecursively
java StockSpan
java SlidingWindowMaximum
java CircularTour
java ZeroSumSubarrays
java PairWithGivenSum
java LongestConsecutiveSequence
java CustomHashMap
java TwoSum

Input is entered through the terminal when prompted.

All Java source files contain no comments.
