# Single Number II

**Difficulty:** 🟡 **Medium**  
**Topics:** `Array` `Bit Manipulation`  
**LeetCode Link:** [Single Number II](https://leetcode.com/problems/single-number-ii/)

---

## Solutions

### ☕ Java (`solution.java`)

- **Synchronized:** January 1, 2027
- **Language:** `Java`
- **Source File:** [`solution.java`](solution.java)

#### 💡 Approach & Intuition

> The solution uses a HashMap to store the frequency count of each integer in the input array and then iterates through the map to find the key with a count of one.

#### ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — *The algorithm iterates through the array of size N once to populate the map and then iterates through the map entries, which contains at most N/3 + 1 unique elements.*
- **Space Complexity:** `O(N)` — *The HashMap stores up to N/3 + 1 unique integers from the input array, requiring linear space relative to the input size.*
