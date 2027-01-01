# N-Repeated Element in Size 2N Array

**Difficulty:** 🟢 **Easy**  
**Topics:** `Array` `Hash Table` `Pigeonhole Principle`  
**LeetCode Link:** [N-Repeated Element in Size 2N Array](https://leetcode.com/problems/n-repeated-element-in-size-2n-array/)

---

## Solutions

### ☕ Java (`solution.java`)

- **Synchronized:** January 1, 2027
- **Language:** `Java`
- **Source File:** [`solution.java`](solution.java)

#### 💡 Approach & Intuition

> The solution uses a hash map to count the frequency of each element in the array and then iterates through the map's keys to find the element that appears N times.

#### ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — *Iterating through the array of length 2N and inserting into the hash map takes linear time, and iterating through the map keys takes proportional time to the number of unique elements, which is bounded by N+1.*
- **Space Complexity:** `O(N)` — *The hash map stores up to N+1 unique elements in the worst case, requiring linear extra space.*
