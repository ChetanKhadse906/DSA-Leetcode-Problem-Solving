<h2><a href="https://leetcode.com/problems/bulb-switcher/">319. Bulb Switcher</a></h2>
<h3>Medium</h3>
<hr>

<p>There are <code>n</code> bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.</p>

<p>On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the <code>i</code><sup>th</sup> round, you toggle every <code>i</code> bulb. For the <code>n</code><sup>th</sup> round, you only toggle the last bulb.</p>

<p>Return <em>the number of bulbs that are on after <code>n</code> rounds</em>.</p>

<p>&nbsp;</p>

<p><strong>Example 1:</strong></p>

<img width="421" height="321" alt="image" src="https://github.com/user-attachments/assets/1a40321f-c367-4058-aaf6-2b5d29381f97" />


<pre>
<strong>Input:</strong> n = 3
<strong>Output:</strong> 1
<strong>Explanation:</strong> At first, the three bulbs are [off, off, off].
After the first round, the three bulbs are [on, on, on].
After the second round, the three bulbs are [on, off, on].
After the third round, the three bulbs are [on, off, off].
So you should return 1 because there is only one bulb is on.
</pre>

<p><strong>Example 2:</strong></p>

<pre>
<strong>Input:</strong> n = 0
<strong>Output:</strong> 0
</pre>

<p><strong>Example 3:</strong></p>

<pre>
<strong>Input:</strong> n = 1
<strong>Output:</strong> 1
</pre>

<p>&nbsp;</p>

<p><strong>Constraints:</strong></p>
<ul>
  <li><code>0 &lt;= n &lt;= 10<sup>9</sup></code></li>
</ul>
