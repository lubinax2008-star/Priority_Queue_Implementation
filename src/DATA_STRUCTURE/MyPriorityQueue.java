package DATA_STRUCTURE;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyPriorityQueue<E extends Comparable<E>> implements Iterable<E> {

    private E[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 11;

    @SuppressWarnings("unchecked")
    public MyPriorityQueue() {
        heap = (E[]) new Comparable[DEFAULT_CAPACITY];
        size = 0;
    }

  
    public void offer(E value) {
        add(value);
       
    }

    public boolean add(E value) {
        if (size == heap.length) {
        	ensureCapacity();
        }
        heap[size] = value;
        heapUp(size);
        size++;
		return false;
    }

  
    public E poll() {
        if (size == 0) {
        	return null;
        }

        E root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapDown(0);
        return root;
    }

    public E peek() {
        if (size == 0) {
        	return null;
        }
        return heap[0];
    }


    public boolean remove(E value) {
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(value)) {
                heap[i] = heap[size - 1];
                size--;
                heapUp(i);
                heapDown(i);
                return true;
            }
        }
        return false;
    }

   
    public boolean contains(E value) {
        for (int i = 0; i < size; i++) {
            if (heap[i].equals(value)) return true;
        }
        return false;
    }

    public E get(int index) {
        if (index < 0 || index >= size) {
        	throw new IndexOutOfBoundsException("Invalid index");
        }
            
        return heap[index];
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
        	heap[i] = null;
        }
        size = 0;
    }

    public int size() { 
    	return size; 
    }
  
    
    public boolean isEmpty() { 
    	return size == 0; 
    }

 
    public Iterator<E> iterator() {
        return new HeapIterator();
    }

    private class HeapIterator implements Iterator<E> {
        int index = 0;
        int lastReturned = -1;

        public boolean hasNext() { 
        	return index < size; 
        	}

        public E next() {
            if (!hasNext()) {
            	throw new NoSuchElementException();
            }
            lastReturned = index;
            return heap[index++];
        }

        public void remove() {
            if (lastReturned == -1) {
            	throw new IllegalStateException("Call next() before remove()");
            } 
            int removeIndex = lastReturned;
            heap[removeIndex] = heap[size - 1];
            size--;

            heapUp(removeIndex);
            heapDown(removeIndex);

            index = lastReturned;
            lastReturned = -1;
        }
    }

 
    private void heapUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap[index].compareTo(heap[parent]) >= 0) {
            	 break;
            }
            
            swap(index, parent);
            index = parent;
        }
    }

    private void heapDown(int index) {
        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int smallest = index;

            if (left < size && heap[left].compareTo(heap[smallest]) < 0) {
            	smallest = left;
            }
                

            if (right < size && heap[right].compareTo(heap[smallest]) < 0) {
            	 smallest = right;
            }
               

            if (smallest == index) {
            	break;
            }

            swap(index, smallest);
            index = smallest;
        }
    }

  
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (size == heap.length) {
            int newCapacity = heap.length + (heap.length >> 1); 

            E[] newHeap = (E[]) new Comparable[newCapacity];

            for (int i = 0; i < size; i++) {
                newHeap[i] = heap[i];
            }

            heap = newHeap;
        }
    }



    private void swap(int i, int j) {
        E tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

 
    public String toString() {
        return Arrays.toString(Arrays.copyOf(heap, size));
    }
    
    
    public Object[] toArray() {
        return Arrays.copyOf(heap, size);
    }
    
    
    public static void main(String[] args) {

        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();

        System.out.println("Adding elements...");
        pq.add(10);
        pq.add(5);
        pq.offer(2);
        pq.add(1);
        pq.add(20);
        System.out.println("Pq.poll: "+pq.add(10));
 

        System.out.println("Heap: " + pq);
        System.out.println("\nPeek: " + pq.peek());
        System.out.println("Size: " + pq.size());
        System.out.println("Contains 10? " + pq.contains(10));

        System.out.println("\nIterator traversal:");
        for (int x : pq) System.out.print(x + " ");
        System.out.println();

        System.out.println("\nRemoving 5...");
        pq.remove(5);
        System.out.println("Heap: " + pq);

        System.out.println("\nPolling elements:");
        while (!pq.isEmpty()) {
        	  System.out.println("Polled: " + pq.poll());
        }
          
        System.out.println("\nAdding again...");
        pq.add(40);
        pq.add(3);
        pq.add(12);
        pq.add(20);

        System.out.println("Heap: " + pq);
        System.out.println("\nClearing heap...");
        pq.clear();
        System.out.println("Heap after clear: " + pq);
        System.out.println("work");
    }
}




