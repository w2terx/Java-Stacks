import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Project3Tester {

    SynchronizedBoundedStack b1;

    // this just makes each test have a common stack for basic tests
    @BeforeEach
    void initialize() {
        b1 = new SynchronizedBoundedStack(5);
    }

    // tests push
    @Test
    void testPush() {
        b1.push(3);
        assertEquals(3, b1.peek());
    }

    // tests peek with 2 pushes and 2 pops
    @Test
    void test() {
        b1.push(3);
        b1.push(4);
        assertEquals(4, b1.peek());
        assertEquals(4, b1.pop());
        assertEquals(3, b1.pop());
    }

    // checks if the initial array is empty
    @Test
    void testIsEmpty() {
        assert (b1.isEmpty());
    }

    // checks that push leaves an element in the array
    @Test
    void testIsNotEmpty() {
        b1.push(1);
        assert (!b1.isEmpty());
    }

    @Test
    void testIsFull() {
        b1.push(1);
        b1.push(2);
        b1.push(3);
        assert (!b1.isFull());
        b1.push(4);
        assert (!b1.isFull());
        b1.push(5);
        assert (b1.isFull());
        b1.pop();
        b1.push(5);
        assert (b1.isFull());
    }

    @Test
    void emptyEqual() {
        SynchronizedBoundedStack first = new SynchronizedBoundedStack(5);
        SynchronizedBoundedStack second = new SynchronizedBoundedStack(5);

        assert (first.equals(second));
    }

    @Test
    void notEqual() {
        SynchronizedBoundedStack first = new SynchronizedBoundedStack(5);
        SynchronizedBoundedStack second = new SynchronizedBoundedStack(5);
        first.push(1);
        second.push(2);
        assert (!first.equals(second));
    }

    /*
     * @Test
     * void isEqual() {
     * SynchronizedBoundedStack first = new SynchronizedBoundedStack(5);
     * SynchronizedBoundedStack second = new SynchronizedBoundedStack(5);
     * first.push(1);
     * first.push(2);
     * first.push(3);
     * first.push(4);
     * first.push(5);
     * second.push(1);
     * second.push(2);
     * second.push(3);
     * second.push(4);
     * second.push(5);
     * 
     * assert (first.equals(second));
     * }
     * 
     * @Test
     * void differentEqual() {
     * SynchronizedBoundedStack first = new SynchronizedBoundedStack(5);
     * SynchronizedBoundedStack second = new SynchronizedBoundedStack(5);
     * first.push(1);
     * first.push(2);
     * first.push(3);
     * first.push(4);
     * first.push(5);
     * second.push(1);
     * second.push(2);
     * second.push(3);
     * second.push(4);
     * second.push(5);;
     * 
     * assert (first.equals(second));
     * }
     * 
     * @Test
     * void smallEqual() {
     * SynchronizedBoundedStack first = new SynchronizedBoundedStack(5);
     * SynchronizedBoundedStack second = new SynchronizedBoundedStack(5);
     * first.push(1);
     * first.push(2);
     * 
     * second.push(1);
     * second.push(2);
     * 
     * assert (first.equals(second));
     * }
     * 
     * 
     * 
     */
    /*
     * 
     * 
     * 
     * // checks if the stacks are equal with a large capacity.
     * // checks time complexity
     * 
     * @Test
     * void isEqual() {
     * SynchronizedBoundedStack first = new SynchronizedBoundedStack(100000000);
     * SynchronizedBoundedStack second = new SynchronizedBoundedStack(100000000);
     * assert (first.equals(second));
     * }
     * 
     * // makes the stacks not equal by pushing one to the stack and making
     * // them different sizes then compares them
     * 
     * @Test
     * void notEquals() {
     * SynchronizedBoundedStack stack2 = new SynchronizedBoundedStack(20);
     * SynchronizedBoundedStack other2 = new SynchronizedBoundedStack(10);
     * other2.push(1);
     * assert (!stack2.equals(other2));
     * }
     * 
     * 
     * // checks the speed of slowIsEqual(single thread) this is returned in the
     * // junit shows speeds that it executes,
     * // it will not show in the output to console
     * 
     * @Test
     * void isSlowEqual() {
     * SynchronizedBoundedStack first = new SynchronizedBoundedStack(100000000);
     * SynchronizedBoundedStack second = new SynchronizedBoundedStack(100000000);
     * assert (first.slowIsEqual(second));
     * }
     * 
     * // checks if it will get a deadlock from too many pushes
     * // and checks that it is empty at the end
     * 
     * @Test
     * void equalsEmpty() {
     * SynchronizedBoundedStack stack = new SynchronizedBoundedStack(5);
     * final int RUN_COUNT = 100;
     * Runnable run1 = new Producer(stack, RUN_COUNT);
     * Runnable run2 = new Producer(stack, RUN_COUNT);
     * Runnable run3 = new Consumer(stack, 2 * RUN_COUNT);
     * 
     * Thread thread1 = new Thread(run1);
     * Thread thread2 = new Thread(run2);
     * Thread thread3 = new Thread(run3);
     * 
     * thread1.start();
     * thread2.start();
     * thread3.start();
     * try {
     * thread1.join();
     * thread2.join();
     * thread3.join();
     * } catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     * SynchronizedBoundedStack tester = new SynchronizedBoundedStack(5);
     * stack.equals(tester);
     * assert (stack.equals(tester));
     * }
     * 
     * // checks that when there is only 1, 1 in each int array they will be equal
     * 
     * @Test
     * void Equals1() {
     * // creates two stack of large size, so I can add producer runs to test
     * SynchronizedBoundedStack stack = new SynchronizedBoundedStack(200);
     * SynchronizedBoundedStack other = new SynchronizedBoundedStack(200);
     * 
     * // creates producers, consumers, and runs then to populate and
     * // depopulate the stack
     * Runnable run1 = new ProducerSame(stack, 11);
     * Runnable run2 = new ProducerSame(other, 1);
     * Runnable run3 = new Consumer(stack, 10);
     * Thread thread1 = new Thread(run1);
     * Thread thread2 = new Thread(run2);
     * Thread thread3 = new Thread(run3);
     * thread1.start();
     * thread2.start();
     * thread3.start();
     * // joins all the threads
     * try {
     * thread1.join();
     * thread2.join();
     * thread3.join();
     * }
     * // catch the interupts, but it doesn't seem to happen
     * catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     * assert (stack.equals(other));
     * }
     * 
     * 
     * 
     * // checks the same as notEquals but with the same size
     * 
     * @Test
     * void notEqualsSS() {
     * SynchronizedBoundedStack stack2 = new SynchronizedBoundedStack(20);
     * SynchronizedBoundedStack other2 = new SynchronizedBoundedStack(20);
     * other2.push(1);
     * assert (!stack2.equals(other2));
     * }
     * 
     * // an additional check for notEquals but the array is small
     * 
     * @Test
     * void notEqualsSmall() {
     * SynchronizedBoundedStack stack2 = new SynchronizedBoundedStack(3);
     * SynchronizedBoundedStack other2 = new SynchronizedBoundedStack(1);
     * other2.push(1);
     * assert (!stack2.equals(other2));
     * }
     * 
     * // same as notEqualsSmall above, but with both arrays of the same size
     * 
     * @Test
     * void notEqualsSmallSS() {
     * SynchronizedBoundedStack stack2 = new SynchronizedBoundedStack(1);
     * SynchronizedBoundedStack other2 = new SynchronizedBoundedStack(1);
     * other2.push(1);
     * assert (!stack2.equals(other2));
     * }
     * 
     * // checks equals on big arrays by adding 10,000 1's to each
     * 
     * @Test
     * void equalsBig() {
     * // creates stacks with capacity of 10,000
     * SynchronizedBoundedStack stack2 = new SynchronizedBoundedStack(10000);
     * SynchronizedBoundedStack other2 = new SynchronizedBoundedStack(10000);
     * // add the 10,000 1's with 2 producers being used in 2 threads
     * Runnable run1 = new ProducerSame(stack2, 10000);
     * Runnable run2 = new ProducerSame(other2, 10000);
     * Thread thread1 = new Thread(run1);
     * Thread thread2 = new Thread(run2);
     * thread1.start();
     * thread2.start();
     * // join threads
     * try {
     * thread1.join();
     * thread2.join();
     * }
     * // catch interrupts
     * catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     * 
     * assert (stack2.equals(other2));
     * }
     * 
     * // checks if they are equal if they are uneven in capacity
     * // , since we only care about the array portions that are filled.
     * 
     * @Test
     * void equalUneven() {
     * // creates a stack of 11 and another of 14 capacity
     * SynchronizedBoundedStack stack3 = new SynchronizedBoundedStack(11);
     * SynchronizedBoundedStack other3 = new SynchronizedBoundedStack(14);
     * // fills each stack with only 11 1's
     * Runnable run10 = new ProducerSame(stack3, 11);
     * Runnable run20 = new ProducerSame(other3, 11);
     * Thread thread10 = new Thread(run10);
     * Thread thread20 = new Thread(run20);
     * thread10.start();
     * thread20.start();
     * // join threads
     * try {
     * thread10.join();
     * thread20.join();
     * }
     * // catch interrupts
     * catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     * // because sometimes when testing it would flip to true,
     * // even when it always equals false this way
     * boolean val = !stack3.equals(other3);
     * assert (!val);
     * }
     * 
     * // checks if the stack is empty after 100 threads push 100 times
     * // and then 50 threads pop 200 times
     * 
     * @Test
     * void emptyBig() {
     * // creates the stack
     * SynchronizedBoundedStack stack = new SynchronizedBoundedStack(100);
     * // sets the number of times each stack should run
     * final int RUN_NUM = 100;
     * // creates an array of threads that each have a producer run 100 times
     * Thread[] producerList = new Thread[100];
     * for (int i = 0; i < producerList.length; i++) {
     * producerList[i] = new Thread(new Producer(stack, RUN_NUM));
     * }
     * 
     * // creates an array of threads that each have a consumer run 200 times
     * Thread[] consumerList = new Thread[50];
     * for (int i = 0; i < consumerList.length; i++) {
     * consumerList[i] = new Thread(new Consumer(stack, 2 * RUN_NUM));
     * }
     * // starts both the thread lists, and peeks whenever it
     * // starts a consumer to check if periodic peeks work
     * for (int i = 0; i < producerList.length; i++) {
     * producerList[i].start();
     * }
     * for (int i = 0; i < consumerList.length; i++) {
     * consumerList[i].start();
     * System.out.println("Peeked " + stack.peek());
     * }
     * 
     * // join the threads
     * try {
     * for (int i = 0; i < producerList.length; i++) {
     * producerList[i].join();
     * }
     * for (int i = 0; i < consumerList.length; i++) {
     * consumerList[i].join();
     * }
     * // catches any interrupts
     * } catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     * // lets us know no deadlock happened with a print,
     * // and checks if any elements remain so we can debug
     * finally {
     * System.out.println("Done");
     * for (int i = 0; i < stack.getTop(); i++) {
     * System.out.println("Element " + i + " of the stack is " +
     * stack.getElements()[i]);
     * 
     * }
     * }
     * assert (stack.isEmpty());
     * }
     * 
     * // tests if the stack is full when filled with 11, 1's
     * 
     * @Test
     * void full() {
     * // creates the stack and runs the producer 11 times
     * SynchronizedBoundedStack stack3 = new SynchronizedBoundedStack(11);
     * Runnable run10 = new ProducerSame(stack3, 11);
     * Thread thread10 = new Thread(run10);
     * thread10.start();
     * try {
     * thread10.join();
     * 
     * }
     * // catchs any interrupts
     * catch (InterruptedException e) {
     * e.printStackTrace();
     * }
     * assert (stack3.isFull());
     * }
     */

    @Test
    public void any() {
    }
}
