DSA Practice Sheet Java Solutions

PC-1 Prime Number Checker
Input: 61
Output: Prime
Time Complexity: O(sqrt(N))
Auxiliary Space: O(1)

PC-2 Number Digit Reversal
Input: 1234
Output: 4321
Time Complexity: O(d), where d is the number of digits
Auxiliary Space: O(1)

TC-1 Linear Search
Sample array: {8, 61, 2, 3, 4, 0}
Best case with target 8: O(1)
Worst case with target 0 or absent target: O(N)
Average case: O(N)

TC-2 Iterative Binary Search
Sample sorted array: {0, 2, 3, 4, 8, 61}
Searching for 4:
Range [0,5], mid=2, value=3
Range [3,5], mid=4, value=8
Range [3,3], mid=3, value=4
Worst-case comparisons are logarithmic: O(log N)
Auxiliary space: O(1)

TC-3 Merge Sort
Sample array: {8, 61, 2, 3, 4, 0}
Split tree:
{8,61,2,3,4,0}
{8,61,2} | {3,4,0}
{8} | {61,2} | {3} | {4,0}
{8} | {61} | {2} | {3} | {4} | {0}
Time Complexity: O(N log N)
Auxiliary Space: O(N)

SC-1 Linear Search
Auxiliary Space: O(1)

SC-2 Iterative Binary Search
Auxiliary Space: O(1)

SC-3 Merge Sort
Merging requires temporary arrays, so auxiliary space is O(N).
Insertion Sort uses O(1) auxiliary space.
Quick Sort is generally O(log N) auxiliary space for recursion in the average case and can reach O(N) in the worst case.
