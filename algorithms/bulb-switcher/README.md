# Bulb Switcher

**Difficulty:** 🟡 **Medium**  
**Topics:** `Math` `Brainteaser`  
**LeetCode Link:** [Bulb Switcher](https://leetcode.com/problems/bulb-switcher/)

---

## Solutions

### ☕ Java (`solution.java`)

- **Synchronized:** December 24, 2026
- **Language:** `Java`
- **Source File:** [`solution.java`](solution.java)

#### 💡 Approach & Intuition

> The algorithm finds the number of bulbs that remain on after 'n' rounds by calculating the integer square root of 'n', since only bulbs with an odd number of divisors (perfect squares) remain on.

#### ⏱️ Complexity Analysis

- **Time Complexity:** `O(1)` — *The square root operation takes constant time regardless of the input size n.*
- **Space Complexity:** `O(1)` — *No additional data structures or memory are used beyond the primitive return value.*
