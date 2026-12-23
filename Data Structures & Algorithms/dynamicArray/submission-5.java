class DynamicArray {

    private int[] arr;
    private int capacity;
    private int size;
    public DynamicArray(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    public int get(int i) {
        return this.arr[i];
    }

    public void set(int i, int n) {
        this.arr[i] = n;
    }

    public void pushback(int n) {
        if (capacity == size)
            resize();
        arr[size] = n;
        size++;
    }

    public int popback() {
        if (size >= 0)
            size--;
        return this.arr[size];
    }

    private void resize() {
        this.capacity *= 2;
        int[] newArr = new int[this.capacity];
        for (int i=0; i<size; i++) {
            newArr[i] = arr[i];
        }
        arr=newArr;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
