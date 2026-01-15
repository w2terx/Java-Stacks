/**
 * This ProducerSame class is a version of a Producer that only pushes the same
 * value repeatedly onto a shared SynchronizedBoundedStack.
 * This is a useful process to test whether two stacks are equal when they are
 * filled with the same values in different threads.
 */
public class ProducerSame implements Runnable {
    private final SynchronizedBoundedStack stack; // This stores the stack that it will push values to.
    private final int count; // This stores the number of values to push onto the stack.

    /**
     * Constructor that initializes the producer with the stack and the number of
     * times it should push the same repeated value.
     * 
     * @param stack The shared stack to push to.
     * @param count The total number of items to push, which are all the same value.
     */
    public ProducerSame(SynchronizedBoundedStack stack, int count) {
        this.stack = stack; // This stores the stack to use within the run() method.
        this.count = count; // This stores the number of items to push.
    }

    /**
     * The run method runs when the thread starts.
     * It pushes the integer value 1 onto the stack a "count" number of times.
     * This makes sure that both stacks are being compared with identical values,
     * which will be useful for multithread testing within the equals() method.
     */
    @Override
    public void run() {
        for (int i = 0; i < count; i++) { // Repears a "count" number of times
            stack.push(1); // Always pushes the same value onto the stack.
        }
    }
}
