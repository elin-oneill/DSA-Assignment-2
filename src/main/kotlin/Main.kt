package org.example

/**
 * A node in a doubly linked list.
 *
 * Each node stores a piece of data and has references to both
 * the previous and the next node in the list.
 *
 * @param T the type of data stored in this node.
 * @property data the actual value stored.
 * @property prev reference to the previous node, or null if this is the head.
 * @property next reference to the next node, or null if this is the tail.
 */
data class Node<T> (
    var data: T,
    var prev: Node<T>? = null,
    var next: Node<T>? = null
)

/**
 * A doubly linked list implementation.
 *
 * Provides basic operations to add, remove, and inspect elements
 * from both ends of the list.
 *
 * @param T the type of data stored in the list.
 */
class LinkedList<T> {
    var head: Node<T>? = null
    var tail: Node<T>? = null

    /**
     * Adds the element [data] to the front of the linked list.
     *
     * If the list is empty, both head and tail will point to the new node.
     * Otherwise, the new node is inserted before the current head.
     *
     * @param data the element to insert.
     */
    fun pushFront(data: T) {
        val newNode = Node(data)
        if (head == null) {
            head = newNode
            tail = newNode
        } else {
            newNode.next = head
            head?.prev = newNode
            head = newNode
        }
    }

    /**
     * Adds the element [data] to the back of the linked list.
     *
     * If the list is empty, both head and tail will point to the new node.
     * Otherwise, the new node is inserted after the current tail.
     *
     * @param data the element to insert.
     */
    fun pushBack(data: T) {
        val newNode = Node(data)
        if (tail == null) {
            head = newNode
            tail = newNode
        } else {
            newNode.prev = tail
            tail?.next = newNode
            tail = newNode
        }
    }

    /**
     * Removes an element from the front of the list.
     *
     * If the list is empty, it is unchanged.
     *
     * @return the value at the front of the list or null if none exists.
     */
    fun popFront(): T? {
        if (head == null) return null
        val poppedValue = head?.data
        head = head?.next
        head?.prev = null
        if (head == null) {
            tail = null
        }
        return poppedValue
    }

    /**
     * Removes an element from the back of the list.
     *
     * If the list is empty, it is unchanged.
     *
     * @return the value at the back of the list or null if none exists.
     */
    fun popBack(): T? {
        if (tail == null) return null
        val result = tail?.data
        tail = tail?.prev
        tail?.next = null
        if (tail == null) {
            head = null
        }
        return result
    }

    /**
     * Returns the value at the front of the list without removing it.
     *
     * @return the front element or null if the list is empty.
     */
    fun peekFront(): T? {
        return head?.data
    }

    /**
     * Returns the value at the back of the list without removing it.
     *
     * @return the back element or null if the list is empty.
     */
    fun peekBack(): T? {
        return tail?.data
    }

    /**
     * Checks whether the list is empty.
     *
     * @return true if the list has no elements, false otherwise.
     */
    fun isEmpty(): Boolean {
        return head == null
    }
}

/**
 * A stack (LIFO: Last-In, First-Out) implementation backed by [LinkedList].
 *
 * @param T the type of data stored in the stack.
 * @property list the underlying linked list used to store elements.
 */
class Stack<T>(private val list: LinkedList<T>) {

    /**
     * Adds [data] to the top of the stack.
     *
     * @param data the element to push onto the stack.
     */
    fun push(data: T) = list.pushFront(data)

    /**
     * Removes the element at the top of the stack.
     *
     * If the stack is empty, it remains unchanged.
     *
     * @return the value at the top of the stack or null if none exists.
     */
    fun pop(): T? = list.popFront()

    /**
     * Returns the value at the top of the stack without removing it.
     *
     * @return the top element or null if the stack is empty.
     */
    fun peek(): T? = list.peekFront()

    /**
     * Checks whether the stack is empty.
     *
     * @return true if the stack has no elements, false otherwise.
     */
    fun isEmpty(): Boolean = list.isEmpty()
}

/**
 * A queue (FIFO: First-In, First-Out) implementation backed by [LinkedList].
 *
 * @param T the type of data stored in the queue.
 * @property list the underlying linked list used to store elements.
 */
class Queue<T>(private val list: LinkedList<T>) {

    /**
     * Adds [data] to the end of the queue.
     *
     * @param data the element to enqueue.
     */
    fun enqueue(data: T) = list.pushBack(data)

    /**
     * Removes the element at the front of the queue.
     *
     * If the queue is empty, it remains unchanged.
     *
     * @return the value at the front of the queue or null if none exists.
     */
    fun dequeue(): T? = list.popFront()

    /**
     * Returns the value at the front of the queue without removing it.
     *
     * @return the front element or null if the queue is empty.
     */
    fun peek(): T? = list.peekFront()

    /**
     * Checks whether the queue is empty.
     *
     * @return true if the queue has no elements, false otherwise.
     */
    fun isEmpty(): Boolean = list.isEmpty()
}

// See "Practice Exercises 3-5.kt" next for "Practice Problems with Stacks and Queues"
