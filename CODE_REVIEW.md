Review Category - Questions

1. Naming conventions. Are variable and method names descriptive?
    - Cryptic naming sense (a, sc, ...)
    - Vague naming sense. (display...) Could be improved.
    - accountName and balance should be private.

2. Code formatting - Is the code properly organized?
    - They're alright, could be improved.

3. Logical errors - Does the program behave according to requirements?
    - Negative and zero amounts are accepted:
    - Depositing -500 takes out money,
    - Withdrawing -500 adds money.
    - Scanner is never closed, leaks...

4. Input validation - Are invalid names, ages, and grades rejected?
    - Amounts aren't checked...
    - Scanner accepts infinity and NaN values

5. Exception handling - Are unexpected errors handled?
    - Typing inputs that aren't numbers crashes the program...

6. Duplicate code - Can repeated operations be simplified?
    - "Enter amount" and nextDouble()
    - "New balance"

7. Security - Is user input handled safely?
    - No login.
    - No transaction history.
    - public static...

8. Maintainability - Can the program be easily modified?
    - Lotsa static, hard to test / reuse.
    - deposit / withdraw has messages, could be better so it doesn't mix logic.
    - Switches could be better in this case, instead of chain if/else's

9. Testing - Test cases.
    - Called out on top.