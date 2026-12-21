# Library Management System

Academic Java console application demonstrating object-oriented programming and text-file storage. This is the original source baseline with synthetic user data and generated binaries removed.

## Features

Role-specific menus for Admin, Librarian, Clerk and Borrower; book search and management, loans, returns, renewals, holds and fines. Individual workflows are not yet fully tested.

## Run locally

Install a JDK, then from the repository root run:

```sh
cd src
javac -d ../bin *.java
java -cp ../bin LibraryManagementSystem
```

Demo names: `DemoAdmin1` (Admin menu), `DemoLibrarian1`, `DemoClerk1`, `DemoBorrower1` (Login menu). No passwords are implemented in the original application.

## Limitations

Academic demonstration only; not suitable for production. Name-only login, inconsistent write paths, and incomplete persistence require improvement. Use synthetic data only.
