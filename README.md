# Object-Oriented Programming (OOP) Lab

![Java](https://img.shields.io/badge/language-Java-orange)
![JDK](https://img.shields.io/badge/JDK-21-blue)
![IDE](https://img.shields.io/badge/IDE-Eclipse-purple)

Java implementations of the assignments for the **Object-Oriented Programming** lab. The assignments move from basic classes and objects to inheritance, interfaces, polymorphism and exception handling.

**Author:** Swarali Marwadi ([@swarali-marwadi](https://github.com/swarali-marwadi))

---

## Table of Contents

- [Assignments](#assignments)
- [Repository Structure](#repository-structure)
- [Getting Started](#getting-started)
- [Running a Program](#running-a-program)
- [Sample Runs](#sample-runs)
- [Notes](#notes)

---

## Assignments

| # | Project | Description | OOP Concepts | Main Class |
|---|---------|-------------|--------------|------------|
| 1 | [`Assign1_MyDateClass`](Assign1_MyDateClass) | A `date` class that stores and prints birth dates | Classes, objects, fields | `Assign1_MyDate.date` |
| 2 | [`Assign2_ComplexNumbersOperations`](Assign2_ComplexNumbersOperations) | Magnitude, conjugate, addition and subtraction of complex numbers | Constructors, methods returning objects, method chaining | `Assign2_ComplexNumbers.complexNumbers` |
| 3 | [`Assign3_StudentResultDatabase`](Assign3_StudentResultDatabase) | Student records with top-grade display, update and delete | Array of objects, encapsulating data and behaviour | `Assign3_StudentResult.topgrade` |
| 4 | [`Assign4_StringOperations`](Assign4_StringOperations) | String utilities: first, last and middle characters (monogram is a work in progress) | `String` methods, helper classes | `assign4_Strings.StringOp` |
| 5 | [`Assign5_Shapes`](Assign5_Shapes) | Area and perimeter of a circle, square and right-angled triangle | Interfaces, polymorphism | `interfaceShapes.MainM` |
| 6 | [`Assign6_BookshopApplication`](Assign6_BookshopApplication) | Bookstore with textbooks and novels, inventory listing and total value | Inheritance, `super`, `ArrayList` | `final_BookShop.BookStore` |
| 7 | [`Assign7_BankingApplications`](Assign7_BankingApplications) | Savings and current accounts with deposit, withdraw and interest | Inheritance, method overriding | `BankSystem.MainM` |
| 8 | [`Assign8_VehicleHierarchy`](Assign8_VehicleHierarchy) | Car, airplane and boat sharing a common vehicle base | Interface + inheritance hierarchy, method overriding | `Vehicle.MainM` |
| 9 | [`Assign9_InbuiltExceptionHandling`](Assign9_InbuiltExceptionHandling) | Handling `ArithmeticException`, `ArrayIndexOutOfBoundsException` and `NullPointerException` | `try` / `catch` / `finally`, exception hierarchy | `ExceptionHandling.MainM` |

---

## Repository Structure

Each assignment is a standalone Eclipse project:

```
OOP_Lab/
├── Assign1_MyDateClass/
│   └── src/Assign1_MyDate/date.java
├── Assign2_ComplexNumbersOperations/
├── Assign3_StudentResultDatabase/
├── Assign4_StringOperations/
├── Assign5_Shapes/
├── Assign6_BookshopApplication/
├── Assign7_BankingApplications/
├── Assign8_VehicleHierarchy/
├── Assign9_InbuiltExceptionHandling/
└── README.md
```

---

## Getting Started

### Prerequisites

- **JDK 21** (the projects are configured for Java 21)
- **Git**
- *Optional:* Eclipse IDE, to open the projects directly

### Clone

```bash
git clone https://github.com/swarali-marwadi/OOP_Lab.git
cd OOP_Lab
```

---

## Running a Program

### Option 1: Eclipse

1. Choose **File → Import → General → Existing Projects into Workspace**.
2. Select the cloned `OOP_Lab` folder and tick the assignments you want.
3. Right-click the project's main class, then choose **Run As → Java Application**.

### Option 2: Command line

Compile into an `out` folder and run the main class from the table above. For example, for Assignment 5:

```bash
cd Assign5_Shapes
javac -d out src/interfaceShapes/MainM.java
java -cp out interfaceShapes.MainM
```

The same pattern works for every project: replace the folder, the source path and the main class.

---

## Sample Runs

**Assignment 5: Shapes**

Choose `3` (Right Angled Triangle), enter base `3` and height `4`, then `0` to exit:

```
Area of Triangle = 6.0
Perimeter of Triangle = 12.0
```

**Assignment 7: Banking**

Create a savings account (ID `101`, balance `5000`, interest rate `5`), deposit `500`, then display all accounts:

```
-------Account Details------
Account ID: 101
Account Type: Savings
Intrest Rate: 5
Account Balance: 5500
```

**Assignment 9: Exception Handling**

No input needed:

```
/ by zero exception
Finally after Arithmetic Exception catch block

Out of Bound Array Index Exception
Finally after Array Index Out Of Bounds Exception catch block

Cannot invoke 'String.length()' because 'str' is null
Finally after Null Pointer Exception catch block
```

---

## Notes

- Menu-driven programs repeat until you choose `0` to exit.
- Each project includes a `module-info.java` file, which is created by Eclipse and can be ignored when compiling from the command line.

