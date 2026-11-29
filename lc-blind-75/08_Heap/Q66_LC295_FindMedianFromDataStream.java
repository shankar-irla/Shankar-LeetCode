
/*
===========================================================
PROBLEM 66/75: LEETCODE 295
FIND MEDIAN FROM DATA STREAM
===========================================================

DIFFICULTY: HARD
TOPIC: HEAP / PRIORITY QUEUE
PATTERN: TWO HEAPS

-----------------------------------------------------------
1. PROBLEM STATEMENT
-----------------------------------------------------------

Design a data structure that supports:

1. addNum(int num):
   Adds an integer to the data stream.

2. findMedian():
   Returns the median of all numbers added so far.

MEDIAN RULES:

- Odd number of elements:
  Return the middle element.

- Even number of elements:
  Return the average of the two middle elements.

EXAMPLE:

Input:
addNum(1)
addNum(2)
findMedian()
addNum(3)
findMedian()

Output:
1.5
2.0

-----------------------------------------------------------
2. APPROACH 1: STORE AND SORT
-----------------------------------------------------------

1. Store all incoming numbers in an ArrayList.
2. Sort the list whenever findMedian() is called.
3. Return the middle element or average of two middle elements.

TIME COMPLEXITY:
addNum()      -> O(1)
findMedian()  -> O(n log n)

SPACE COMPLEXITY:
O(n)

DRAWBACK:
Sorting repeatedly is inefficient.

-----------------------------------------------------------
3. APPROACH 2: TWO HEAPS (OPTIMAL)
-----------------------------------------------------------

INTUITION:

Divide the numbers into two halves.

LEFT HEAP:
- Stores the smaller half.
- Uses MAX HEAP.
- Largest element stays at the top.

RIGHT HEAP:
- Stores the larger half.
- Uses MIN HEAP.
- Smallest element stays at the top.

TWO IMPORTANT CONDITIONS:

1. Every element in LEFT must be <= every element
   in RIGHT.

2. The size difference between the heaps must be
   at most 1.

HOW TO INSERT A NUMBER:

Step 1:
Insert the number into the LEFT max heap.

Step 2:
Remove the largest element from LEFT and insert
it into RIGHT.

Step 3:
If RIGHT has more elements than LEFT,
move the smallest element from RIGHT back to LEFT.

WHY?

This maintains the correct ordering and ensures
that LEFT has either the same number of elements
as RIGHT or exactly one extra element.

HOW TO FIND THE MEDIAN:

Case 1: Both heaps have equal size.

Median = (LEFT.peek() + RIGHT.peek()) / 2.0

Case 2: LEFT has one extra element.

Median = LEFT.peek()

-----------------------------------------------------------
4. DRY RUN
-----------------------------------------------------------

Input numbers: 1, 2, 3, 4

Insert 1:
LEFT  = [1]
RIGHT = []
Median = 1

Insert 2:
LEFT  = [1]
RIGHT = [2]
Median = (1 + 2) / 2 = 1.5

Insert 3:
LEFT  = [2, 1]
RIGHT = [3]
Median = 2

Insert 4:
LEFT  = [2, 1]
RIGHT = [3, 4]
Median = (2 + 3) / 2 = 2.5

NOTE:
Heap arrays do not represent fully sorted arrays.
Only the root element is guaranteed to be the heap's
maximum or minimum.

-----------------------------------------------------------
5. JAVA CODE
-----------------------------------------------------------
*/

import java.util.*;

public class Q66_LC295_FindMedianFromDataStream {

    // MAX HEAP:
    // Stores the smaller half of the numbers.
    // Largest element is available at the top.
    private PriorityQueue<Integer> left;

    // MIN HEAP:
    // Stores the larger half of the numbers.
    // Smallest element is available at the top.
    private PriorityQueue<Integer> right;

    // Constructor
    public Q66_LC295_FindMedianFromDataStream() {

        // Reverse order creates a MAX HEAP.
        left = new PriorityQueue<>(Collections.reverseOrder());

        // Default PriorityQueue creates a MIN HEAP.
        right = new PriorityQueue<>();
    }

    // Adds a new number to the data stream.
    public void addNum(int num) {

        // STEP 1:
        // Insert the number into the MAX HEAP.
        left.offer(num);

        // STEP 2:
        // Move the largest element from LEFT to RIGHT.
        // This maintains the ordering of both halves.
        right.offer(left.poll());

        // STEP 3:
        // If RIGHT has more elements than LEFT,
        // move the smallest element from RIGHT to LEFT.
        // This keeps LEFT equal in size or one element larger.
        if (right.size() > left.size()) {
            left.offer(right.poll());
        }
    }

    // Returns the median of all inserted numbers.
    public double findMedian() {

        // CASE 1:
        // Both heaps have equal number of elements.
        // Median is the average of their root elements.
        if (left.size() == right.size()) {

            // Convert to double to avoid integer division.
            return ((double) left.peek() + right.peek()) / 2.0;
        }

        // CASE 2:
        // LEFT has one extra element.
        // Its root is the middle element.
        return left.peek();
    }

    // Main method for testing.
    public static void main(String[] args) {

        Q66_LC295_FindMedianFromDataStream obj =
            new Q66_LC295_FindMedianFromDataStream();

        // Insert 1 and 2.
        obj.addNum(1);
        obj.addNum(2);

        // Median = (1 + 2) / 2 = 1.5
        System.out.println(obj.findMedian());

        // Insert 3.
        obj.addNum(3);

        // Median = 2
        System.out.println(obj.findMedian());

        // Insert 4.
        obj.addNum(4);

        // Median = (2 + 3) / 2 = 2.5
        System.out.println(obj.findMedian());
    }
}

/*
-----------------------------------------------------------
6. OUTPUT
-----------------------------------------------------------

1.5
2.0
2.5

-----------------------------------------------------------
7. COMPLEXITY ANALYSIS
-----------------------------------------------------------

addNum():
- Two heap operations.
- Each heap operation takes O(log n).
- Overall: O(log n).

findMedian():
- Only accesses heap roots.
- Overall: O(1).

SPACE COMPLEXITY:
- Stores all n numbers in two heaps.
- Overall: O(n).

-----------------------------------------------------------
8. IMPORTANT INTERVIEW POINTS
-----------------------------------------------------------

1. Why use two heaps?
   To efficiently maintain the smaller and larger halves.

2. Why MAX HEAP on the left?
   To access the largest number in the smaller half.

3. Why MIN HEAP on the right?
   To access the smallest number in the larger half.

4. Why balance the heaps?
   To make the median accessible directly from their roots.

5. Why use 2.0 instead of 2?
   To ensure floating-point division.

6. Can findMedian() be O(1)?
   Yes. Both heap roots are directly accessible.

-----------------------------------------------------------
9. MEMORY TRICK
-----------------------------------------------------------

LEFT  = MAX HEAP = Smaller half
RIGHT = MIN HEAP = Larger half

EQUAL SIZE:
Median = Average of both roots.

LEFT BIGGER:
Median = LEFT root.

ADD NUMBER:
LEFT -> RIGHT -> Balance.

TIME:
Add = O(log n)
Median = O(1)

===========================================================
*/
