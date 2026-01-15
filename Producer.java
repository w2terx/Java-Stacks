/**
 * The Producer class pushes a sequence of integers onto a shared
 * SynchronizedBoundedStack. This class was designed to be used by multiple
 * threads simultaneously so that we can test the stack implementation.
 */
public class Producer implements Runnable {
    // This is the shared stack that the producer class will push the values onto.
    private final SynchronizedBoundedStack stack;
    // This is the number of values the producer should push.
    private final int count;

    /**
     * Constructor that initializes the producer with a stack and a number of items
     * to actually push.
     * 
     * @param stack The shared stack to push to.
     * @param count The total number of items the producer should push.
     */
    public Producer(SynchronizedBoundedStack stack, int count) {
        this.stack = stack; // This stores the stack to use within the run() method.
        this.count = count; // This stores the number of items to push.
    }

    /**
     * The run method runs when the thread is started.
     * It pushes a sequence of integers starting from 0 to count - 1 onto the stack.
     */
    @Override
    public void run() {
        for (int i = 0; i < count; i++) { // Repeat the push operation a "count" number of times
            stack.push(i); // Pushes the current value onto the stack.
        }
    }
}
