import org.example.LinkedList
import org.example.Stack
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

/**
 * Unit tests for the [Stack] class.
 *
 * The stack is backed by a [LinkedList], and these tests ensure that
 * push, pop, peek, and isEmpty operations behave according to
 * Last-In-First-Out (LIFO), as stacks should.
 */
class StackTest {

    /**
     * Tests that elements are added to the stack correctly
     * and that the top of the stack is updated with each push.
     */
    @Test
    fun push() {
        val stack = Stack(LinkedList<Int>())
        stack.push(3)
        stack.push(4)
        stack.push(5)

        // The last pushed element (5) should be at the top
        assertEquals(5, stack.peek())
    }

    /**
     * Tests that elements are removed/popped from the stack
     * in Last-In-First-Out (LIFO) order.
     */
    @Test
    fun pop() {
        val stack = Stack(LinkedList<Int>())
        stack.push(3)
        stack.push(4)
        stack.push(5)

        // Popping should remove elements in reverse insertion order
        assertEquals(5, stack.pop())
        assertEquals(4, stack.pop())
        assertEquals(3, stack.pop())
        assertNull(stack.pop()) // Stack is now empty
    }

    /**
     * Tests peeking at the top of the stack without removing elements.
     */
    @Test
    fun peek() {
        val stack = Stack(LinkedList<Int>())
        assertNull(stack.peek())   // Empty stack should return null

        stack.push(1)
        assertEquals(1, stack.peek()) // Top should be 1

        stack.push(2)
        assertEquals(2, stack.peek()) // Top should now be 2

        stack.pop()
        assertEquals(1, stack.peek()) // After popping, top should return to 1
    }

    /**
     * Tests that the stack correctly identifies when it is empty or non-empty.
     */
    @Test
    fun isEmpty() {
        val stack = Stack(LinkedList<Int>())
        assertTrue(stack.isEmpty()) // New stack should be empty

        stack.push(123)
        assertFalse(stack.isEmpty()) // Adding an element makes it non-empty

        stack.pop()
        assertTrue(stack.isEmpty()) // Removing the last element makes it empty again
    }
}