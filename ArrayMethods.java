import java.util.Arrays;


/**
 * Program using string method
 * @author nathan
 * @version v1.0
 * @since 09/28/2025
 */
public class ArrayMethods {
   
    private int[] myArray;
   
    public ArrayMethods() {
        myArray = new int[] {7, 8, 8, 3, 4, 9, 8, 7};
    }
   
    public int count() {
        int count = 0;
        for (int value : myArray) {
            count++;
        }
        return count;
    }
   
    public int sum() {
        int total = 0;
        for (int i = 0; i < myArray.length; i++) {
            total += myArray[i];
        }
        return total;
    }
   
    public double average() {
        return (double) sum() / count();
    }
   
    public int findMax() {
        int max = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
            }
        }
        return max;
    }
   
    public int findIndexOfMax() {
        int max = myArray[0];
        int maxIndex = 0;
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }
   
    public int findLast(int value) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == value) {
                return i;
            }
        }
        return -1;
    }
   
    public int[] findAll(int value) {
        int count = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == value) {
                count++;
            }
        }
       
        int[] indices = new int[count];
        int index = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == value) {
                indices[index] = i;
                index++;
            }
        }
        return indices;
    }
   
    public void print(int[] array) {
        System.out.print("{");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
   
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }
   
    public int[] getArray() {
        return myArray;
    }
   
    public void reverseArray(int[] array) {
        int start = 0;
        int end = array.length - 1;
        while (start < end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }
    }
}
