class ArrayQueue<T> {
    private Object[] data;
    private int front;
    private int size;

    public ArrayQueue() { this(8); }
    public ArrayQueue(int cap) {
        data = new Object[Math.max(2, cap)];
        front = 0; size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private int realIndex(int i) { return (front + i) % data.length; }

    private void ensureCapacity(int need) {
        if (need <= data.length) return;
        int newCap = data.length * 2;
        while (newCap < need) newCap *= 2;
        Object[] nd = new Object[newCap];
        for (int i = 0; i < size; i++) nd[i] = data[realIndex(i)];
        data = nd;
        front = 0;
    }


    public void enqueue(T val) {
        ensureCapacity(size + 1);
        data[realIndex(size)] = val;
        size++;
    }


    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (size == 0) return null;
        T val = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        size--;
        return val;
    }

    public void enqueueFront(T val) {
        ensureCapacity(size + 1);
        front = (front - 1 + data.length) % data.length;
        data[front] = val;
        size++;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[realIndex(i)]);
        }
        sb.append("]");
        return sb.toString();
    }
}
