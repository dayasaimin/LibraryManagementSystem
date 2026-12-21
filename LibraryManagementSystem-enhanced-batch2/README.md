# Library Management System — Enhanced Batch 2
Java console academic demo. Original OOP classes retained. Run with JDK 11+ from repository root:

```sh
cd src
javac -d ../bin *.java
java -cp ../bin LibraryManagementSystem
```

Demo accounts: Admin 0, Librarian 1, Borrower 2, Clerk 9. All original synthetic accounts use `LibraryDemo2027!`. Passwords are salted PBKDF2 hashes in credentials.properties. New users are prompted to set a password. Password input is visible in this console version. Never use real personal information or passwords. Run from src so all text data use the same directory. This is not production authentication: local files can be edited by anyone with filesystem access.

Batch 1: unified login, role menu and action checks, own borrower profile, shared scanner, integer input retry, logout to main menu, preserved stored user IDs, consistent user file paths. Compilation and scripted login tests passed for four roles, incorrect password, invalid numeric input, invalid menu choice, own profile and fine display. Compiler unchecked warnings remain. Book/loan/hold persistence, CSV validation, safe atomic writes, and full workflows remain pending. No production or live deployment.

Batch 2: partial case-insensitive search by title, subject, author, ID and category; duplicate ID and blank/comma field rejection; new books always available; update with save/cancel; delete confirmation and issued/reserved book protection; per-book reservation lists; atomic catalog writes and strict catalog loading. Each ID represents one physical copy, not a quantity. Scripted console checks: admin login, title search, add, duplicate rejection, update, restart persistence, delete cancellation and deletion. Loan and reservation persistence still pending; do not use for real library operations. Catalog writes may save issued flags without loan records until transaction persistence is implemented.
