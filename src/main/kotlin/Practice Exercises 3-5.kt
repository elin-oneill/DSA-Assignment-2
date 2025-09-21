package org.example

/*
Exercise 3: How would you reverse the elements in a stack (i.e., put the elements at the top of the stack on the bottom
and vice versa)? You can use as many additional stacks and queues as temporary storage in your approach.

ANSWER:
Pop the elements in the stack and then push them into an empty queue one by one. Once in the queue, pop the elements
from the queue to an empty stack. Since stacks are LIFO and queues are FIFO, the order of elements will be reversed.

EXAMPLE:
Stack {1,2,3} --> pop "1", push "1" to queue, repeat for next element until empty.
Queue {3,2,1} --> pop "1", push "1" to stack, repeat for next element until empty.
Stack {3,2,1}!

IMPLEMENTATION BELOW:
 */

/**
 * Reverses the elements of a stack.
 *
 * The reversal is done using an auxiliary [Queue] as temporary storage.
 * The algorithm works as follows:
 *
 * 1. Pop all elements from the stack and enqueue them into the queue.
 *    (Since a stack is LIFO and a queue is FIFO, this inverts the order.)
 * 2. Dequeue all elements from the queue and push them back into the stack.
 *    (Now the stack is reversed compared to its original state.)
 *
 * @param stack the [Stack] to be reversed.
 * @return the same [Stack] instance, but with its elements in reversed order.
 */
fun <T> reverseStack(stack: Stack<T>): Stack<T> {
    val queue = Queue(LinkedList<T>())

    // Step 1: Move all elements from stack to queue
    while (!stack.isEmpty()) {
        // !! is safe here because we already check !isEmpty()
        queue.enqueue(stack.pop()!!)
    }

    // Step 2: Move all elements back from queue to stack
    while (!queue.isEmpty()) {
        stack.push(queue.dequeue()!!)
    }

    // Return the stack in reversed order
    return stack
}

/**
 * Demonstrates reversing a stack using [reverseStack].
 */
fun main() {
    val stack = Stack(LinkedList<Int>())

    // Push elements so the stack looks like [top → 1, 2, 3 → bottom]
    stack.push(3)
    stack.push(2)
    stack.push(1)

    println("Original Stack (top first):")
    while (!stack.isEmpty()) {
        print("${stack.pop()} ")
    }

    // Refill the stack so we can test reversing it
    stack.push(3)
    stack.push(2)
    stack.push(1)

    // Reverse the stack using our function
    reverseStack(stack)

    println("\nReversed Stack (top first):")
    while (!stack.isEmpty()) {
        print("${stack.pop()} ")
    }
    /* Expected output:
    Original Stack (top first):
    1 2 3
    Reversed Stack (top first):
    3 2 1
     */
}

/*
Exercise 4: Come up with a strategy to solve the valid parentheses problem.

ANSWER:
Go through the string character by character. Everytime you encounter an open bracket, push it to the stack. Everytime
you encounter a closed bracket, pop the most recent element from the stack and make sure the bracket type matches.
If it doesn't match or if the stack is empty, then the string is NOT valid. If you get to the end of the string and the
stack is empty, then the string is valid.
 */

/*
Exercise 5: Solve the copy stack problem (source: University of Washington CSE122)

Given a stack return a copy of the original stack (i.e., a new stack with the same values as the original, stored in the
same order as the original). Your method should create the new stack and fill it up with the same values that are
stored in the original stack.

You may use one queue as auxiliary storage.

ANSWER:
Take your stack and pop one element at a time and push that element to the queue. Once the original stack is empty, pop
elements from the queue back to the original stack. Since stacks are LIFO and queues are FIFO, the original stack should
be in the opposite order it was originally. Now, pop one element at a time from the original stack onto the new "copy
stack" until the original stack is empty. Return the copy stack which will have the same values in the same order as the
original stack had at the start.

EXAMPLE:
stack= [1,2,3] ; queue= [] ; copy stack = []. -->
stack= [] ; queue= [3,2,1] ; copy stack = []. -->
stack= [3,2,1] ; queue= [] ; copy stack = []. -->
stack= [] ; queue= [] ; copy stack = [1,2,3].
 */