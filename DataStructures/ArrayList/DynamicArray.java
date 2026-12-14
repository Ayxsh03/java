package DataStructures.ArrayList;

public class DynamicArray {

    private int[] arr;
    private int capacity = 10;
    private int size = 0;
    
    public DynamicArray() {
        this(10);
    }

    public DynamicArray(int newCapacity) {
        if (newCapacity < 0 ) {
            throw new IllegalArgumentException(String.format("Capacity %d not allowed", newCapacity));
        }
        capacity = newCapacity;
        arr = new int[capacity];
    }

    // Helper functions 
    private boolean isFull(){
        return size == capacity;
    }

    private void growCapacity() {
        if (capacity > Integer.MAX_VALUE / 2) {
            throw new IllegalStateException("Cannot double array capacity");
        }

        int newCapacity = (capacity == 0) ? 1 : capacity * 2;
        ensureCapacity(newCapacity);
    }
    
    private void checkValidIndex(int index) {
        if (index < 0 || index >= size) {  // [0, size) or [0, size - 1]
            throw new IndexOutOfBoundsException(
                String.format("Index: %d, Size: %d", index, size));
        }
    }

    private void checkValidIndexForInsert(int index) {
        if (index < 0 || index > size) {  // [0, size]
            throw new IndexOutOfBoundsException(
                String.format("Index: %d, Size: %d", index, size));
        }
    }

    // Public APIs
    public int size() {
        return size;
    }

    public void add(int el) {
        if (isFull()) growCapacity();
        arr[size++] = el;
    }

    public void add(int index, int el) {
        checkValidIndexForInsert(index);
        if (isFull()) growCapacity();
        
        for (int i = size - 1; i >= index; i--) {
            arr[i + 1] = arr[i];
        }
        arr[index] = el;
        size++;
    }

    public int get(int index) {
        checkValidIndex(index);
        return arr[index];
    }

    public void set(int index, int element) {
        checkValidIndex(index);
        arr[index] = element;
    }

    public void remove(int index) {
        checkValidIndex(index);
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
        arr[size] = 0;
    }

    public boolean contains(int element) {
        return indexOf(element) != -1;
    }

    public int indexOf(int element) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == element) return i;
        }
        return -1;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        // for (int i = 0; i < size; i++) {
        //     arr[i] = 0;
        // }
        size = 0;
    }

    public void trimToSize() {
        if (size == capacity) return;

        int newArr[] = new int[size];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }
        capacity = size;
        arr = newArr;
    }

    public void ensureCapacity(int minCapacity) {
        if (minCapacity <= capacity) return;
        
        int newArr[] = new int[minCapacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
        capacity = minCapacity;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(arr[i]);
            if(i != size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
