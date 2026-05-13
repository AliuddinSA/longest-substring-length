📌 Problem

Find the length of the longest substring (or substring itself in another version) such that all characters are unique.

🚀 Approach
Sliding Window + HashSet
Use two pointers: left and right
Use HashSet to store characters in current window
Expand window using right
If duplicate found:
shrink window from left until duplicate is removed
Track maximum window size
⚙️ Time Complexity
⏱ O(n)
Each character is added and removed at most once
Both pointers move only forward
💾 Space Complexity
📦 O(k) or O(n)
k = number of unique characters in the window
Worst case: all characters are unique → O(n)
🧠 Key Idea

Maintain a valid window with all unique characters at all times using a HashSet.

🔥 Techniques Used
Sliding Window
Two Pointers
HashSet
