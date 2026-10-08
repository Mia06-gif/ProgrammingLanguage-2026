// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        //Task 1
        System.out.println(Exercises.isEven(10));

        //Task 2
        System.out.println(Exercises.max3(6, 12, 8 ));

        //Task 3
        System.out.println(Exercises.dayType(6));

        //Task 4
        System.out.println(Exercises.sumTo(5));

        //Task 5
        System.out.println(Exercises.countDigits(12345));

        //Task 6
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println(Exercises.sum(numbers));

        //Task 7
        System.out.println(Exercises.max(numbers));

        //Task 8
        System.out.println(Exercises.countEvens(numbers));

        //Task 10
        System.out.println(Exercises.isPalindrome("level"));

        //Stretch A
        int[] values = {4, 9, 9, 7};
        System.out.println(Exercises.secondLargest(values));

        // Press Shift+F10 or click the green arrow button in the gutter to run the code.
        for (int i = 1; i <= 5; i++) {

            // Press Shift+F9 to start debugging your code. We have set one breakpoint
            // for you, but you can always add more by pressing Ctrl+F8.
            System.out.println("i = " + i);
        }
    }
}