Name: Logan Lewis
Project Date: 4/13/25
Language: Java
Project Type: Multithreaded Data Structure with Thread Safe Stacks

---

Project Description: 
This project implements a thread safe bounded stack using locking mechanics through Java’s ReentrantLock and Condition objects. The stack allows safe access to push, pop, and peek methods without introducing any race conditions. The implementation includes logic to handle blocking and signaling for thread coordination and features a multithreaded equals() method that compares the stack contents using four different threads.

The project is built in Java and uses different concepts to simulate a safe resource sharing environment.

---

Features:
Thread Safe Push/Pop/Peek - Uses locks and conditions that ensure safe access to the stack.
Signal and Wait Mechanics - Threads can wait using Condition.await() and notify other threads with signalAll() when the state of the stack changes.
Blocking - Push will wait when full and push/pop will wait when they are empty.
Multithreaded equals() - Compares the content within two stacks using 4 threads, each of them handling part of the array.
Verification of 7 Tests - All of our biggest methods (push, pop, peek, isEmpty, isFull, and equals) have validation from the Project3Tester.java file that confirm their correct behavior in a single-threaded environment.

---

Project Structure:
SynchronizedBoundedStack.java - Implements stack operations with ReentrantLocks and Conditions. Handles push, pop, peek, along with a multithreaded equals() method.
BoundedStack.java - An abstract class that provides the structure and signatures.
Project3Tester.java - Contains Test methods in order to verify the correct behavior of single-threaded stack methods and equals() functionality.
Producer.java - Pushes a sequence of integers to the stack, which are used to simulate producers.
Consumer.java - Pops a number of elements from the stack, which is used to simulate consumers.
ProducerSame.java - Pushes identical values repeatedly onto the stack for testing the stacks with the same content.

---

How to Use:
1 - Make sure all of the .java files are in the same project folder.
2 - Add JUnit 5 to your build path within your IDE.
3 - Run the Project3Tester.java file using your IDE's built-in "Run Tests" feature.
4 - Read the test output or the Debug Console to see the pass/fail messages, thread activity, and multithreaded comparisons.

---

Test Behaviors:
All 7 of the required single-threaded tests are passed (testPush, test, testIsEmpty, testIsNotEmpty, testIsFull, emptyEqual, and notEqual).
The additional tests that are commented out can be uncommented to simulate other conditions.
Print statements within the SynchronizedBoundedStack.java file confirm all behaviors and show behaviors within each step.

---

Input Handling:
All of the methods use thread safe locking mechanics to prevent any data corruption.
A blocking mechanic makes sure that consumers wait if the stack is empty and for producers to wait if the stack is full.
There are conditions used instead of a sleep mechanic to improve both efficiency and responsiveness.
The equals() method separates the array into 4 parts and uses threads to compare different sections while waiting, using a condition, until all of the threads finish.
A consistent locking and unlocking pattern ensures that nothing can interfere during an operation.