class ArrayStack<T> {
    private Object[] data;
    private int top;

    public ArrayStack() { this(8); }
    public ArrayStack(int cap) {
        data = new Object[Math.max(2, cap)];
        top = 0;
    }

    public boolean isEmpty() { return top == 0; }
    public int size() { return top; }

    private void ensureCapacity(int need) {
        if (need <= data.length) return;
        int newCap = data.length * 2;
        while (newCap < need) newCap *= 2;
        Object[] nd = new Object[newCap];
        System.arraycopy(data, 0, nd, 0, top);
        data = nd;
    }

    public void push(T val) {
        ensureCapacity(top + 1);
        data[top++] = val;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == 0) return null;
        T val = (T) data[--top];
        data[top] = null;
        return val;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < top; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}
