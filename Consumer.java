/**
 * The Consumer class pops values from a shared SynchronizedBoundedStack. This
 * class was designed for multithread testing to simulate consumers removing
 * elements from a stack.
 */
public class Consumer implements Runnable {
    // This is the shared stack that the consumer class will pop the values from.
    private final SynchronizedBoundedStack stack;
    // This is the number of times this consumer should pop from the stack.
    private final int count;

    /**
     * Constructor that initializes the consumer with the stack that it will pop
     * from along with the number of pop operations that it should perform.
     * 
     * @param stack The shared stack to pop from.
     * @param count The number of pop operations that it should perform.
     */
    public Consumer(SynchronizedBoundedStack stack, int count) {
        this.stack = stack; // This stores the stack to use within the run() method.
        this.count = count; // This stores the number of items to push.
    }

    /**
     * The run method runs when the thread starts.
     * It performs a "count" number of pop operations on the shared stack.
     * If the stack is empty, the pop method will wait until an element is available
     * to pop.
     * The thread will block information util it cna pop an item each time.
     */
    @Override
    public void run() {
        for (int i = 0; i < count; i++) { // Repeats a "count" number of times.
            stack.pop(); // Tries to pop the top value from the stack, but if it is empty it will block
                         // information until an element becomes available to pop.
        }
    }
}
