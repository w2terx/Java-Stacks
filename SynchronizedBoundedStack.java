import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * This class is a thread safe implementation that uses locks and conditions to
 * support push, pop, and peek operations.
 * This class also deals with multithreaded operations and any race conditions
 * are handled.
 */
public class SynchronizedBoundedStack extends BoundedStack {

    // This lock synchronizes the access to the stack.
    private final ReentrantLock lock = new ReentrantLock();
    // This condition waits when the stack is full, which is used in push.
    private final Condition notFull = lock.newCondition();
    // This condition waits when the stack is empty, which is used in pop and peek.
    private final Condition notEmpty = lock.newCondition();

    // Constructor that initializes the stack with a given capacity.
    public SynchronizedBoundedStack(int capacity) {
        super(capacity);
    }

    // This method pushes an element onto the stack and waits if the stack is full.
    @Override
    public void push(int t) {
        lock.lock(); // Aquires a lock to prevent other threads from modifying it during this push
                     // operation.
        try {
            while (isFull()) { // Waits until the stack has space.
                notFull.await();
            }
            elements[top] = t; // Places the item at the top index.
            top++; // Increment top.
            System.out.println("[push] Pushed: " + t + " | New top = " + top);
            notEmpty.signalAll(); // Notifies any waiting threads that the stack is no longer "empty".
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restores any interrupted status if the exception is thrown.
        } finally {
            lock.unlock(); // Unlocks the lock so that the other threads can continue.
        }
    }

    // Pops an element from the stack and waits if the stack is empty.
    @Override
    public int pop() {
        lock.lock(); // Acquires a lock to prevent other threads from modifying it during this pop
                     // operation.
        try {
            while (isEmpty()) { // Waits until the stack has elements within it.
                notEmpty.await();
            }
            top--; // Decrements top.
            int value = elements[top]; // Gets the item off the stack.
            System.out.println("[pop] Popped: " + value + " | New top = " + top);
            notFull.signalAll(); // Notifies any waiting threads that the stack is no longer "full".
            return value; // Returns the popped item.
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1; // This is what we call a fallback return to deal with the interruption.
        } finally {
            lock.unlock(); // Unlocks the stack so that the other threads can continue.
        }
    }

    // Returns the top element from the stack without removing it and waits if the
    // stack is empty.
    @Override
    public int peek() {
        lock.lock(); // Acquires a lock to prevent other threads from modifying it during this peek
                     // operation.
        try {
            while (isEmpty()) { // Wait until the stack has an element available to peek.
                notEmpty.await();
            }
            int value = elements[top - 1]; // Looks at the top value of the stack, but does not decrement the top
                                           // element.
            System.out.println("[peek] Peeked at: " + value + " | Top = " + top);
            return value; // Returns the peeked item.
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1; // This is what we call a fallback return to deal with the interruption.
        } finally {
            lock.unlock(); // Unlocks the stack so that the other threads can continue.
        }
    }

    // This method will return true if the stack is currently empty.
    @Override
    public boolean isEmpty() {
        boolean result = (top == 0); // Checks if top is at 0.
        System.out.println("[isEmpty] Stack is " + (result ? "empty" : "not empty"));
        return result;
    }

    // This method will return true if the stack is currently full.
    @Override
    public boolean isFull() {
        boolean result = (top == capacity); // Checks if the top capacity has been reached.
        System.out.println("[isFull] Stack is " + (result ? "full" : "not full") + " | Top = " + top);
        return result;
    }

    // This method returns the current number of elements within the stack.
    @Override
    public int getSize() {
        return top;
    }

    // Compares two stacks using 4 threads and waits using a condition variable.
    @Override
    public boolean equals(BoundedStack other) {
        if (other == null || !(other instanceof SynchronizedBoundedStack)) {
            return false; // Can't compare to a null value, so it will return false.
        }

        SynchronizedBoundedStack otherStack = (SynchronizedBoundedStack) other;

        this.lock.lock(); // Locks this stack so it cannot be modified while an operation is going on.
        otherStack.lock.lock(); // Locks the other stack so that it cannot be modified while an operation is
                                // going on.
        try {
            int size = this.getSize(); // These get the sizes of both of the stacks.
            int otherSize = otherStack.getSize();

            System.out.println("[equals] Checking equality between two stacks.");
            System.out.println("[equals] this.size = " + size + ", other.size = " + otherSize);

            if (size != otherSize) {
                System.out.println("[equals] Sizes do not match. Returning false.");
                return false; // If the stacks are different sizes then they are not equal and will return
                              // false.
            }
            // Creates local copies of the stacks here to compare them.
            int[] a = new int[size];
            int[] b = new int[size];
            System.arraycopy(this.elements, 0, a, 0, size);
            System.arraycopy(otherStack.elements, 0, b, 0, size);

            final boolean[] isEqual = { true }; // This is a shared boolean that is used by all the threads to determine
                                                // if a mismatch has occured.
            final int threadCount = 4; // This is the number of threads we are using.
            final int chunkSize = (int) Math.ceil((double) size / threadCount); // This is the size of each chunk
                                                                                // comparison.
            final Thread[] threads = new Thread[threadCount]; // Array that holds the 4 threads that will compare each
                                                              // part of the stack.

            final ReentrantLock doneLock = new ReentrantLock(); // This is the lock for tracking when all of the threads
                                                                // are done.
            final Condition allDone = doneLock.newCondition(); // This is the condition that pauses the main thread to
                                                               // wait until all the other threads have finished with
                                                               // their operations.
            final int[] completed = { 0 }; // This counts the completed threads.

            // This creates and starts each of the threads.
            for (int i = 0; i < threadCount; i++) {
                final int index = i; // This is the thread number.
                final int start = index * chunkSize; // This signals the start of this specified chunk.
                final int end = Math.min(start + chunkSize, size); // This serves as the end of this specified chunk.

                // This is the runnable task that compares a part of our array.
                threads[i] = new Thread(new Runnable() {
                    public void run() {
                        int j = start; // Starts to compare at this given position.
                        System.out.println(
                                "[equals] Thread-" + index + " comparing positions " + start + " to " + (end - 1));

                        while (j < end && isEqual[0]) { // Checks each element within this chunk.
                            if (a[j] != b[j]) {
                                System.out.println("[equals] Mismatch at position " + j + ": " + a[j] + " != " + b[j]);
                                isEqual[0] = false; // If there is a mismatch found, it will set our result equal to
                                                    // false.
                            }
                            j++;
                        }
                        // This marks the thread as complete and if it is the last one, it gives the
                        // signal.
                        doneLock.lock(); // Locks the doneLock so we can update the count of finished threads.
                        try {
                            completed[0]++; // Increments the completed thread count.
                            if (completed[0] == threadCount) {
                                allDone.signal(); // Notifies the main thread when all of them are done.
                            }
                        } finally {
                            doneLock.unlock(); // Unlocks the doneLock when we have updated the count of finished
                                               // threads.
                        }

                        System.out.println("[equals] Thread-" + index + " finished.");
                    }
                });
                threads[i].start(); // Stars the thread to begin comparing the specified section.
            }

            // This is the main thread that waits for all the threads to finish.
            doneLock.lock(); // Locks so that it can wait for all the threads to finish.
            try {
                // Our main thread will wait here until the others have finished. It checks our
                // completed counter and uses the allDone condition.
                while (completed[0] < threadCount) {
                    allDone.await(); // Here is where it waits until all the other threads have finished.
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // If it gets interrupted, it will restore the status.
            } finally {
                doneLock.unlock(); // This unlocks the doneLock when it is done waiting or there is an exception
                                   // that occurs.
            }

            System.out.println("[equals] Result: " + isEqual[0]);
            return isEqual[0]; // This returns trie if all of the elements have matched correctly and will
                               // return false otherwise.

        } finally {
            // We always unlock both the stacks after our comparisons have been done.
            otherStack.lock.unlock(); // This unlocks the lock on the other stack.
            this.lock.unlock(); // This unlocks the lock on this stack.
        }
    }
}
