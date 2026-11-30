class MinHeap {
    int[] harr;
    int capacity;
    int heap_size;

    MinHeap(int cap) {
        heap_size = 0;
        capacity = cap;
        harr = new int[cap];
    }

    int parent(int i) {
        return (i - 1) / 2;
    }

    int left(int i) {
        return (2 * i + 1);
    }

    int right(int i) {
        return (2 * i + 2);
    }

    // Insert a new element
    void insertKey(int k) {

        if (heap_size == capacity) {
            return;
        }

        harr[heap_size] = k;
        heap_size++;

        // Move the inserted element upward if needed
        decreaseKey(heap_size - 1, k);
    }

    // Remove and return the minimum element
    int extractMin() {

        if (heap_size <= 0) {
            return -1;
        }

        if (heap_size == 1) {
            heap_size--;
            return harr[0];
        }

        int root = harr[0];

        // Move the last element to the root
        harr[0] = harr[heap_size - 1];
        heap_size--;

        // Restore Min Heap property
        MinHeapify(0);

        return root;
    }

    // Delete element at index i
    void deleteKey(int i) {

        // Ignore invalid indexes
        if (i < 0 || i >= heap_size) {
            return;
        }

        // Make the selected element the minimum
        decreaseKey(i, Integer.MIN_VALUE);

        // Remove it from the root
        extractMin();
    }

    // Decrease value at index i and move it upward
    void decreaseKey(int i, int new_val) {

        harr[i] = new_val;

        while (i != 0 && harr[parent(i)] > harr[i]) {

            int temp = harr[i];
            harr[i] = harr[parent(i)];
            harr[parent(i)] = temp;

            i = parent(i);
        }
    }

    // Restore Min Heap property downward
    void MinHeapify(int i) {

        int l = left(i);
        int r = right(i);
        int smallest = i;

        if (l < heap_size && harr[l] < harr[smallest]) {
            smallest = l;
        }

        if (r < heap_size && harr[r] < harr[smallest]) {
            smallest = r;
        }

        if (smallest != i) {

            int temp = harr[i];
            harr[i] = harr[smallest];
            harr[smallest] = temp;

            MinHeapify(smallest);
        }
    }
}
