//Import to make a copy of an array
import java.util.Arrays;

//Use <T> for generic array to store any type
public class DynamicArray <T>{

    //Array to store elements
    private T[] data;

    //Keeps track of how many elements are in the array
    private int size;

    //Starting capacity of the array
    private static final int INITIAL_CAPACITY = 10;

    //Constructor that creates a new Object array and casts to T[] because of type erasure
    //The size starts at 0 because nothing is in it
    public DynamicArray() {
        data = (T[]) new Object[INITIAL_CAPACITY];
        size = 0;
    }

    //Private method that doubles the capacity of the array when it is full
    //Arrays.copyOf copies and creates a new array that is twice as large as the current one
    private void resize() {
        data = Arrays.copyOf(data, data.length * 2);

    }

    //Method that adds a new element to the end of DynamicArray
    public void add(T element) {

        //Trigger: if the array is full, resize it first to make more space
        if (size == data.length) {
            resize();
        }

        //Stores new element in next available spot and increases the size
        data[size] = element;
        size++;
    }

    //Method returns the element at the specified index
    public T get(int index) {

        //Checks if index is negative or greater than index
        //If outside index, it throws an error
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Tried to access Index: " + index + ", Element Size: " + size);
        }

        //Returns the element at the requested index
        return data[index];
    }

    //Method removes and returns the element at the specified index
    public T remove(int index) {
        if (index < 0 || index >= size) {

            //Checks if index is negative or greater than index
            //If outside index, it throws an error
            throw new IndexOutOfBoundsException("Tried to access Index: " + index + ", Element Size: " + size);
        }

        //Stores the element that will be removed
        T removed = data[index];

        //Shifts all elements after the removed one to the left
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        //Clears the last occupied spot and decreases the size
        data[size - 1] = null;
        size--;

        //Returned the removed element
        return removed;
    }

    //Method returns the number of elements currently stored in DynamicArray
    public int size() {
        return size;
    }
}
