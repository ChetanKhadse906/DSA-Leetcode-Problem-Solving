<h2><a href="https://leetcode.com/problems/find-all-groups-of-farmland/">1992. Find All Groups of Farmland</a></h2>
<h3>Medium</h3>
<hr>

<p>You are given a <strong>0-indexed</strong> <code>m x n</code> binary matrix <code>land</code> where a <code>0</code> represents a hectare of forested land and a <code>1</code> represents a hectare of farmland.</p>

<p>To keep the land organized, there are designated rectangular areas of hectares that consist entirely of farmland. These rectangular areas are called <strong>groups</strong>. No two groups are adjacent, meaning farmland in one group is <strong>not</strong> four-directionally adjacent to another farmland in a different group.</p>

<p><code>land</code> can be represented by a coordinate system where the top left corner of <code>land</code> is <code>(0, 0)</code> and the bottom right corner of <code>land</code> is <code>(m-1, n-1)</code>. Find the coordinates of the top left and bottom right corner of each <strong>group</strong> of farmland. A <strong>group</strong> of farmland with a top left corner at <code>(r1, c1)</code> and a bottom right corner at <code>(r2, c2)</code> is represented by the 4-length array <code>[r1, c1, r2, c2]</code>.</p>

<p>Return <em>a 2D array containing the 4-length arrays described above for each <strong>group</strong> of farmland in <code>land</code>. If there are no groups of farmland, return an empty array. You may return the answer in <strong>any order</strong></em>.</p>

<p>&nbsp;</p>

<p><strong>Example 1:</strong></p>

<img width="788" height="788" alt="image" src="https://github.com/user-attachments/assets/11283b40-b164-40be-8930-4709d5c04043" />

<pre>
<strong>Input:</strong> land = [[1,0,0],[0,1,1],[0,1,1]]
<strong>Output:</strong> [[0,0,0,0],[1,1,2,2]]
<strong>Explanation:</strong>
The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
</pre>

<p><strong>Example 2:</strong></p>

<img width="755" height="756" alt="image" src="https://github.com/user-attachments/assets/b929638e-0347-4c9f-b190-6ec00133b26d" />

<pre>
<strong>Input:</strong> land = [[1,1],[1,1]]
<strong>Output:</strong> [[0,0,1,1]]
<strong>Explanation:</strong>
The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
</pre>

<p><strong>Example 3:</strong></p>

<img width="547" height="547" alt="image" src="https://github.com/user-attachments/assets/244a8f45-82e5-4c6b-a056-a84b712de6f7" />

<pre>
<strong>Input:</strong> land = [[0]]
<strong>Output:</strong> []
<strong>Explanation:</strong>
There are no groups of farmland.
</pre>

<p>&nbsp;</p>

<p><strong>Constraints:</strong></p>
<ul>
  <li><code>m == land.length</code></li>
  <li><code>n == land[i].length</code></li>
  <li><code>1 &lt;= m, n &lt;= 300</code></li>
  <li><code>land</code> consists of only <code>0</code>'s and <code>1</code>'s.</li>
  <li>Groups of farmland are <strong>rectangular</strong> in shape.</li>
</ul>
