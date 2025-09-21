import org.example.LinkedList
import org.example.Queue
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

/**
 * Unit tests for the [Queue] class.
 *
 * The queue is backed by a [LinkedList], and these tests ensure that
 * enqueue, dequeue, peek, and isEmpty operations behave according to
 * First-In-First-Out (FIFO), as queues do.
 */
class QueueTest {

    /**
     * Tests that elements are added to the queue correctly
     * and that the front of the queue does not change until a dequeue occurs.
     */
    @Test
    fun enqueue() {
        val queue = Queue(LinkedList<Int>())
        queue.enqueue(5)
        queue.enqueue(4)
        queue.enqueue(3)

        // The first enqueued element (5) should remain at the front
        assertEquals(5, queue.peek())
    }

    /**
     * Tests that elements are removed/dequeued from the queue
     * in First-In-First-Out (FIFO) order.
     */
    @Test
    fun dequeue() {
        val queue = Queue(LinkedList<Int>())
        queue.enqueue(1)
        queue.enqueue(2)
        queue.enqueue(3)

        // Dequeue should remove elements in insertion order
        assertEquals(1, queue.dequeue())
        assertEquals(2, queue.dequeue())
        assertEquals(3, queue.dequeue())
        assertNull(queue.dequeue()) // Queue is now empty
    }

    /**
     * Tests peeking at the front of the queue without removing elements.
     */
    @Test
    fun peek() {
        val queue = Queue(LinkedList<Int>())
        assertNull(queue.peek())   // Empty queue should return null

        queue.enqueue(1)
        assertEquals(1, queue.peek()) // Front should be 1

        queue.enqueue(2)
        assertEquals(1, queue.peek()) // Front stays 1 until a dequeue happens

        queue.dequeue()
        assertEquals(2, queue.peek()) // After dequeue, front should move to 2
    }

    /**
     * Tests that the queue correctly identifies when it is empty or non-empty.
     */
    @Test
    fun isEmpty() {
        val queue = Queue(LinkedList<Int>())
        assertTrue(queue.isEmpty()) // New queue should be empty

        queue.enqueue(123)
        assertFalse(queue.isEmpty()) // Adding an element makes it non-empty

        queue.dequeue()
        assertTrue(queue.isEmpty()) // Removing the last element makes it empty again
    }
}