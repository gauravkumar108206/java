package Class;

public class Array {
    public static void main(String[] args) {

        int[] numbers = new int[5];
        // 1. Insert
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;
        // 2. Access
        System.out.println("Access index 2: " + numbers[2]);
        // 3. Update
        numbers[2] = 99;
        System.out.println("Updated index 2: " + numbers[2]);
        // 4. Traverse
        System.out.println("Traversing 1D array:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Elements at index " + i + ": "+ numbers[i]);
        }
        // 5. Length
        System.out.println("Length of 1D array: " + numbers.length );
    }
}
