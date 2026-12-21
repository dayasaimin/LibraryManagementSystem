# Library Management System — Enhanced Release Candidate
Java console academic demo. Original OOP classes retained. Run with JDK 11+ from repository root:

```sh
cd src
javac -d ../bin *.java
java -cp ../bin LibraryManagementSystem
```

Demo accounts: Admin 0, Librarian 1, Borrower 2, Clerk 9. All original synthetic accounts use `LibraryDemo2027!`. Passwords are salted PBKDF2 hashes in credentials.properties. New users are prompted to set a password. Password input is visible in this console version. Never use real personal information or passwords. Run from src so all text data use the same directory. This is not production authentication: local files can be edited by anyone with filesystem access.

Batch 1: unified login, role menu and action checks, own borrower profile, shared scanner, integer input retry, logout to main menu, preserved stored user IDs, consistent user file paths. Compilation and scripted login tests passed for four roles, incorrect password, invalid numeric input, invalid menu choice, own profile and fine display. Compiler unchecked warnings remain. Book/loan/hold persistence, CSV validation, safe atomic writes, and full workflows remain pending. No production or live deployment.

Batch 2: partial case-insensitive search by title, subject, author, ID and category; duplicate ID and blank/comma field rejection; new books always available; update with save/cancel; delete confirmation and issued/reserved book protection; per-book reservation lists; atomic catalog writes and strict catalog loading. Each ID represents one physical copy, not a quantity. Scripted console checks: admin login, title search, add, duplicate rejection, update, restart persistence, delete cancellation and deletion. Loan and reservation persistence still pending; do not use for real library operations. Catalog writes may save issued flags without loan records until transaction persistence is implemented.

## Batches 3–5 — release candidate
Transactions are saved atomically to `src/transactions.txt` (created on first transaction). Issued status is reconstructed from active loans on startup. Staff select borrowers by numeric ID. Reservations use FIFO priority; renewal is limited to one extension of 14 days and blocked for overdue or reserved books. Default loan period is 14 days, overdue fine RM0.50 per calendar day; these are demo policy choices. Returned unpaid fines remain in history and staff can record payment via Check Borrower Fine. Books with historical loans cannot be deleted to preserve references. Borrowers see their own holds.

### Tests
Compile from root: `javac -d bin src/*.java tests/*.java`. Run `TransactionTest` from a disposable directory containing copies of src text and properties files, with N as payment response, then run `TransactionTest restart` in that same directory. 12 assertions passed across both runs; startup and compilation passed. Do not run this test against live data. Full menu regression, malformed transaction recovery, concurrent writers and user creation are not verified. Single-process academic demo only; password input visible and unchecked compiler warnings remain. A transaction write failure stops the program; restart to recover the last saved snapshot. Back up all data files together.
