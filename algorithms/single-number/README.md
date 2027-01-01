# Single Number

**Difficulty:** 🟢 **Easy**  
**Topics:** `Array` `Bit Manipulation`  
**LeetCode Link:** [Single Number](https://leetcode.com/problems/single-number/)

---

## Solutions

### ☕ Java (`solution.java`)

- **Synchronized:** January 1, 2027
- **Language:** `Java`
- **Source File:** [`solution.java`](solution.java)

#### 💡 Approach & Intuition

> The solution uses a HashMap to store the frequency count of each integer in the array and then iterates through the map to find the key with a count of one.

#### ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — *The algorithm performs two linear passes: one to populate the HashMap with N elements and one to iterate through the map keys.*
- **Space Complexity:** `O(N)` — *In the worst case, the HashMap stores N/2 + 1 unique elements from the input array.*
