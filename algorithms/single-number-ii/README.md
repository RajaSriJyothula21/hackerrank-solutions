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

- **Time Complexity:** `O(N)` — *The algorithm performs two linear passes: one to populate the HashMap with N elements and one to iterate through the map entries.*
- **Space Complexity:** `O(N)` — *The HashMap stores up to N/3 + 1 unique elements from the input array, resulting in linear space usage.*
