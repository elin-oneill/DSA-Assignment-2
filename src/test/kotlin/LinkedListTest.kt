import org.example.LinkedList
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

/**
 * Unit tests for the [LinkedList] class.
 *
 * Each test checks that the list operations behave as expected,
 * including pushing, popping, peeking, and checking for emptiness.
 */
class LinkedListTest {

    /**
     * Tests that elements are added to the front of the list correctly.
     */
    @Test
    fun pushFront() {
        val list = LinkedList<Int>()
        list.pushFront(2)
        assertEquals(2, list.peekFront()) // First inserted element should be at the front
        list.pushFront(3)
        assertEquals(3, list.peekFront()) // New front should overwrite previous
    }

    /**
     * Tests that elements are added to the back of the list correctly.
     */
    @Test
    fun pushBack() {
        val list = LinkedList<Int>()
        list.pushBack(2)
        assertEquals(2, list.peekBack()) // First inserted element should be at the back
        list.pushBack(3)
        assertEquals(3, list.peekBack()) // New element should appear at the back
        assertEquals(2, list.peekFront()) // Original element should remain at the front
    }

    /**
     * Tests that elements are removed from the front of the list in the correct order.
     */
    @Test
    fun popFront() {
        val list = LinkedList<Int>()
        list.pushBack(1)
        list.pushBack(2)
        list.pushBack(3)

        // Should remove from the front in FIFO order
        assertEquals(1, list.popFront())
        assertEquals(2, list.popFront())
        assertEquals(3, list.popFront())
        assertNull(list.popFront()) // List is now empty
    }

    /**
     * Tests that elements are removed from the back of the list in the correct order.
     */
    @Test
    fun popBack() {
        val list = LinkedList<Int>()
        list.pushFront(1)
        list.pushFront(2)
        list.pushFront(3)

        // List state is [3, 2, 1]; popping back should remove 1 first and so on
        assertEquals(1, list.popBack())
        assertEquals(2, list.popBack())
        assertEquals(3, list.popBack())
        assertNull(list.popBack()) // List is now empty
    }

    /**
     * Tests peeking at the front of the list without removing elements.
     */
    @Test
    fun peekFront() {
        val list = LinkedList<Int>()
        assertNull(list.peekFront()) // Empty list should return null

        list.pushFront(1)
        list.pushFront(2)
        list.pushFront(3)

        // List state is [3, 2, 1]; front element should be 3
        assertEquals(3, list.peekFront())
    }

    /**
     * Tests peeking at the back of the list without removing elements.
     */
    @Test
    fun peekBack() {
        val list = LinkedList<Int>()
        assertNull(list.peekBack()) // Empty list should return null

        list.pushFront(1)
        list.pushFront(2)
        list.pushFront(3)

        // List state is [3, 2, 1]; back element should be 1
        assertEquals(1, list.peekBack())
    }

    /**
     * Tests that the list correctly identifies when it is empty or non-empty.
     */
    @Test
    fun isEmpty() {
        val list = LinkedList<Int>()
        assertTrue(list.isEmpty()) // New list should be empty

        list.pushFront(123)
        assertFalse(list.isEmpty()) // Adding an element makes it non-empty

        list.popFront()
        assertTrue(list.isEmpty()) // Removing the element makes it empty again
    }
}