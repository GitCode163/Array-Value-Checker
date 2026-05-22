public class ArrayChecker {
    public static void main(String[] args) {

        // An array with numbers
        int[] numbers = {12, 55, 3, 88, 42};

        //Find the largest value
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("The largest value in the array is: " + max);

        if (max > 50) {
            System.out.println("The largest value is greater than 50.");
        } else {
            System.out.println("The largest value is 50 or smaller");
        }
    }
}
