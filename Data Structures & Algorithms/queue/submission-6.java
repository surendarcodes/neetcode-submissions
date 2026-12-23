class DoubleLinkedList {
    int value;
    DoubleLinkedList next, prev;
    public DoubleLinkedList(int value) {
        this(value, null, null);
    }

    public DoubleLinkedList(int value, DoubleLinkedList next, DoubleLinkedList prev) {
        this.value = value;
        this.next = next;
        this.prev = prev;
    }
}
class Deque {

    DoubleLinkedList head, tail;
    public Deque() {
        head = new DoubleLinkedList(-1);
        tail = new DoubleLinkedList(-1);
        head.next = tail;
        tail.prev = head;
    }

    public boolean isEmpty() {
        return this.head.next == this.tail;
    }

    public void append(int value) {
        DoubleLinkedList node = new DoubleLinkedList(value);
        node.prev = tail.prev;
        node.next = tail;
        tail.prev.next = node;
        tail.prev = node;
    }

    public void appendleft(int value) {
        DoubleLinkedList node = new DoubleLinkedList(value);
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public int pop() {
        if (isEmpty())
            return -1;
        
        DoubleLinkedList targetNode = tail.prev;
        DoubleLinkedList prevNode = targetNode.prev;
        prevNode.next = tail;
        tail.prev = prevNode;
        return targetNode.value;
    }

    public int popleft() {
        if (isEmpty()) 
            return -1;
        
        DoubleLinkedList targetNode = head.next;
        DoubleLinkedList nextNode = targetNode.next;
        nextNode.prev = head;
        head.next = nextNode;
        return targetNode.value;
    }
}
