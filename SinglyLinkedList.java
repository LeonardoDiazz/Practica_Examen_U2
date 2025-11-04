class SinglyLinkedList<T> {
    private static class Node<T> {
        T val; Node<T> next;
        Node(T v) { val = v; }
    }
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void addLast(T val) {
        Node<T> n = new Node<>(val);
        if (head == null) { head = tail = n; }
        else { tail.next = n; tail = n; }
        size++;
    }

    public T removeLast() {
        if (head == null) return null;
        if (head == tail) {
            T v = head.val;
            head = tail = null;
            size--;
            return v;
        }
        Node<T> cur = head;
        while (cur.next != null && cur.next != tail) cur = cur.next;
        T v = tail.val;
        cur.next = null;
        tail = cur;
        size--;
        return v;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<T> cur = head;
        boolean first = true;
        while (cur != null) {
            if (!first) sb.append(" -> ");
            sb.append(cur.val);
            first = false;
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
