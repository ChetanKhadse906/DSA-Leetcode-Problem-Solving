## [2270. Number of Ways to Split Array](https://leetcode.com/problems/number-of-ways-to-split-array/)

### Medium

---

You are given a **0-indexed** integer array `nums` of length `n`.

`nums` contains a **valid split** at index `i` if the following are true:

- The sum of the first `i + 1` elements is **greater than or equal to** the sum of the last `n - i - 1` elements.
- There is **at least one** element to the right of `i`. That is, `0 <= i < n - 1`.

Return the number of **valid splits** in `nums`.

---

### Example 1:

**Input:** `nums = [10,4,-8,7]`

**Output:** `2`

**Explanation:**

There are three ways of splitting `nums` into two non-empty parts:

- Split at index `0`: Left sum = 10, Right sum = 3. Valid.
- Split at index `1`: Left sum = 14, Right sum = -1. Valid.
- Split at index `2`: Left sum = 6, Right sum = 7. Invalid.

Thus, the number of valid splits is `2`.

### Example 2:

**Input:** `nums = [2,3,1,0]`

**Output:** `2`

**Explanation:**

There are two valid splits:

- Split at index `1`: Left sum = 5, Right sum = 1.
- Split at index `2`: Left sum = 6, Right sum = 0.

---

### Constraints:

- `2 <= nums.length <= 10^5`
- `-10^5 <= nums[i] <= 10^5`
