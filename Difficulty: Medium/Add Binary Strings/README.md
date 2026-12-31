<h2><a href="https://www.geeksforgeeks.org/problems/add-binary-strings3805/1">Add Binary Strings</a></h2><h3>Difficulty Level : Difficulty: Medium</h3><hr><div class="problems_problem_content__Xm_eO" style="--text-color: var(--problem-text-color);"><p><span style="font-size: 18px;">Given two binary strings <strong>s1</strong> and <strong>s2</strong>, return their <strong>sum </strong>as a binary string. The input strings may contain leading zeros, but the output must not have any leading zeros, except for the single digit “0”.</span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>s1 = "1101", s2 = "111"
<strong>Output:</strong> 10100
<strong>Explanation</strong>: Add the digits from the right, carrying when a column sums to 2 or more.
  1101
+  111<br>------
 10100</span>
</pre><pre><span style="font-size: 18px;"><strong>Input</strong>: s1 = "00100", s2 = "010"
<strong>Output:</strong> 110
<strong>Explanation</strong>: The leading zeros in s1 do not change its value, so “00100” is 100 and “010” is 10. Adding them gives 110.
  100
+  10<br>------
 &nbsp;110</span>
</pre></div><p><span style=font-size:18px><strong>Company Tags : </strong><br><code>Amazon</code>&nbsp;<code>Microsoft</code>&nbsp;<code>Facebook</code>&nbsp;<br><p><span style=font-size:18px><strong>Topic Tags : </strong><br><code>Strings</code>&nbsp;<code>Mathematics</code>&nbsp;