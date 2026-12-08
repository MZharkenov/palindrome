# Palindrome Number

Given an integer `x`, return `true` if its decimal representation reads the same from left to right and from right to left. Otherwise, return `false`.

The input can be any signed 32-bit integer (`-2³¹ ≤ x ≤ 2³¹ − 1`).

| Input | Expected | Explanation |
| --- | --- | --- |
| `121` | `true` | It reads `121` in both directions. |
| `-121` | `false` | Reversing it puts the minus sign at the end. |
| `10` | `false` | It reads `01` in reverse. |

## Solve the exercise

Use JDK 17 or later and Maven. Implement `isPalindrome(int x)` in [PalindromeNumber.java](src/main/java/com/example/palindrome/PalindromeNumber.java), then run the tests from the project root.

```sh
mvn test
```

The starter throws `UnsupportedOperationException`. The tests will fail until you implement the method.
