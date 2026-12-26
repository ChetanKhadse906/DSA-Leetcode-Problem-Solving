# [3842. Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/)

**Easy**

---

You are given an array of integers `bulbs` containing values between `1` and `100`.

There are 100 light bulbs numbered from `1` to `100`, and all of them are initially switched OFF.

For each element `bulbs[i]` in the array:

- If the `bulbs[i]`th light bulb is currently OFF, switch it ON.
- Otherwise, switch it OFF.

Return the list of integers denoting the light bulbs that are ON in the end, sorted in ascending order. If no bulb is ON, return an empty list.

**Example 1:**

**Input:**
```text
bulbs = [10,30,20,10]
```

**Output:**
```text
[20,30]
```

**Explanation:**

- The 10th light bulb is currently OFF. Switch it ON.
- The 30th light bulb is currently OFF. Switch it ON.
- The 20th light bulb is currently OFF. Switch it ON.
- The 10th light bulb is currently ON. Switch it OFF.

In the end, the 20th and 30th light bulbs are ON.

**Example 2:**

**Input:**
```text
bulbs = [100,100]
```

**Output:**
```text
[]
```

**Explanation:**

- The 100th light bulb is currently OFF. Switch it ON.
- The 100th light bulb is currently ON. Switch it OFF.

In the end, no light bulb is ON.

**Constraints:**

- `1 <= bulbs.length <= 100`
- `1 <= bulbs[i] <= 100`