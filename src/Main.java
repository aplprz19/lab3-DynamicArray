// Main class used to test DynamicArray
public class Main {

    public static void main(String[] args) {

        //Creates a new DynamicArray that stores Integer
        DynamicArray<Integer> arr = new DynamicArray<>();



        //Fills positions 0 through 9
        arr.add(100);
        arr.add(200);
        arr.add(300);
        arr.add(400);
        arr.add(500);
        arr.add(600);
        arr.add(700);
        arr.add(800);
        arr.add(900);
        arr.add(1000);

        //Prints current size of the array
        System.out.println("Current size: " + arr.size());

        //Prints elements at their index
        System.out.println("Element at index 0: " + arr.get(0));
        System.out.println("Element at index 1: " + arr.get(1));
        System.out.println("Element at index 2: " + arr.get(2));
        System.out.println("Element at index 9: " + arr.get(9));

        //Add one more element to resize
        arr.add(1100);

        //Print new size after resize
        System.out.println("Size after adding one more element: " + arr.size());

        //Makes sure the element was added at new slot
        System.out.println("Element at index 10: " + arr.get(10));

        //Removes element from index 2 and shifts to the left
        System.out.println("Removed element at index 2: " + arr.remove(2));

        //Prints size after removal
        System.out.println("Size after removal: " + arr.size());

        //Prints and shows the new element at index 2
        System.out.println("New element at index 2: " + arr.get(2));

    }
}
