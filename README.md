# Linked List using Java Generics

## Overview

This project demonstrates the implementation of a Generic Linked List in Java using different use cases. The objective of this assignment is to understand how Linked Lists work and how different operations such as insertion, deletion, searching, sorting, and traversal are performed using Java Generics.

Throughout these use cases, I have implemented different Linked List operations step by step to understand the working of dynamic data structures.

---

## Technologies Used

- Java
- Java Generics
- Eclipse IDE
- JUnit 4
- Object-Oriented Programming (OOP)

---

## Use Cases Implemented

### UC1 - Create a Simple Linked List

Created a generic Linked List by adding the values:

56 → 30 → 70

This use case helped in understanding the basic structure of a Linked List using Node objects.

---

### UC2 - Add Nodes at the Beginning

Created a Linked List by adding nodes at the beginning.

Insertion order:
- 70
- 30
- 56

Final Linked List:

56 → 30 → 70

This use case demonstrates inserting nodes at the head of the Linked List.

---

### UC3 - Append Nodes at the End

Created the Linked List by appending nodes.

Insertion order:
- 56
- 30
- 70

Final Linked List:

56 → 30 → 70

This use case demonstrates insertion at the tail of the Linked List.

---

### UC4 - Insert a Node Between Two Nodes

Inserted the value **30** between **56** and **70**.

Before insertion:

56 → 70

After insertion:

56 → 30 → 70

This use case helped in understanding insertion at a specific position.

---

### UC5 - Delete the First Node

Deleted the head node using the **pop()** method.

Before deletion:

56 → 30 → 70

After deletion:

30 → 70

This demonstrates removing the first node and updating the head.

---

### UC6 - Delete the Last Node

Deleted the tail node using the **popLast()** method.

Before deletion:

56 → 30 → 70

After deletion:

56 → 30

This use case demonstrates deleting the last node and updating the tail.

---

### UC7 - Search a Node

Implemented a search operation to find the node containing the value **30**.

Linked List:

56 → 30 → 70

The search operation traverses the Linked List and returns true when the node is found.

JUnit test case is also implemented for this use case.

---

### UC8 - Insert After a Particular Node

Inserted **40** after the node containing **30**.

Before insertion:

56 → 30 → 70

After insertion:

56 → 30 → 40 → 70

This use case demonstrates searching for a node and inserting a new node after it.

JUnit test case is included.

---

### UC9 - Delete a Particular Node and Find Size

Deleted the node containing **40**.

Before deletion:

56 → 30 → 40 → 70

After deletion:

56 → 30 → 70

Also implemented the **size()** method to count the total number of nodes.

Final size:

3

JUnit test case is included.

---

### UC10 - Sorted Linked List

Refactored the Linked List into a **Sorted Linked List**.

Inserted values in the following order:

56, 30, 40, 70

The Linked List automatically arranges them in ascending order.

Final Linked List:

30 → 40 → 56 → 70

The sorting is performed during every add() operation using Java Comparable.

JUnit test case is also implemented.

---

## Concepts Covered

- Java Generics
- Linked List
- Node Creation
- Head and Tail Operations
- Append
- Insert
- Delete
- Search
- Size Calculation
- Ordered Linked List
- Comparable Interface
- JUnit Testing
- Object-Oriented Programming

---

## Learning Outcome

By completing this project, I gained practical knowledge of Linked List implementation using Java Generics. I learned how nodes are created and connected, how different insertion and deletion operations work, how searching is performed by traversing the list, and how sorting can be achieved while inserting elements. I also understood the importance of writing JUnit test cases to verify the correctness of each Linked List operation.

---

## Author

**Shreya Kambar**

Bridgelabz - Java Data Structures Assignment
