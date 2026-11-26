import java.util.Scanner;

public class Exercises {
    public static void main(String[] args) {

        /*1.Write a program that prints the numbers from 1 to 100 such that:
        If the number is a multiple of 3, you need to print "Fizz" instead of that number.
        If the number is a multiple of 5, you need to print "Buzz" instead of that number.
        If the number is a multiple of both 3 and 5, you need to print "FizzBuzz" instead of that number. */
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            }else if (i % 5 == 0) {
                System.out.println("Buzz");
            }else if (i % 3 == 0) {
                System.out.println("Fizz");
            }else{
                System.out.println("" + i);
            }
    }


        /*2.Write a Java program to reverse a string.
        Test Data: Input a string: The quick brown fox Expected Output: Reverse
        string: xof nworb kciuq ehT*/

        Scanner input = new Scanner(System.in);
        System.out.println("Enter a sentence to revese it: ");
        String sentence = input.nextLine();

        for(int i = sentence.length() - 1; i >= 0; i--){
            System.out.print(sentence.charAt(i));
        }

        //-----------------------------------------

        /*3.Write a program to find the factorial value of any number entered through the keyboard. */

        Scanner input = new Scanner(System.in);

        System.out.print("Please enter a number to calculate the factorial: ");
        int number = input.nextInt();
        int factorial = 1;
        while(number < 0){
            System.out.println("enter a number greater than or equal 0: ");
            number = input.nextInt();
        }
        System.out.print("!" + number + " = "); // example !2 =

        for (int i = number; i != 0; i--) { //i=2
            factorial *= i; // 1 x 2 = 2 ......

            System.out.print(i);
            if (i == 1) {
                break;
            }
            System.out.print(" x ");
        }
        if (number == 0) {
            System.out.println(factorial);
        }else if (number == 1) {
            System.out.println("");
        }else{
            System.out.println(" = " + factorial);
        }

        /*4.Two numbers are entered through the keyboard.
         Write a program to find the value of one number raised to the power of another.
          (Do not use Java built-in method) */

        Scanner input = new Scanner(System.in);

        int result = 1;

            System.out.println("Enter two numbers (base, then exponent): ");
            int num1 = input.nextInt();

            int num2 = input.nextInt();

            for(int i = num2; i > 0; i-- ){

                result *= num1;
            }
            System.out.print(num1 + " ^ " + num2 + " = " + result);



/*5.Write a program that reads a set of integers, and then prints the sum of
the even and odd integers.*/

        Scanner input = new Scanner(System.in);
        System.out.println("Please enter set numbers you want or 0 to calculate: ");
        int num = input.nextInt();
        int evenSum = 0;
        int oddSum = 0;

        while (num != 0) {
            System.out.println("Enter another number or 0 to calculate: ");
            if (num % 2 == 0) {
                evenSum += num;
            } else {
                oddSum += num;
            }
            num = input.nextInt();

        }

        System.out.println("Sum of the even intgers " + evenSum + " and odd intgers " + oddSum);

        /*6.Write a program that prompts the user to input a positive integer. It
should then output a message indicating whether the number is a prime
number. */

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a a positive integer : ");
        int num = input.nextInt();

        boolean check = true;
        for (int i = 2; i < num; i++) {
            if(num % i == 0 ){
                check = false;
                break;
            }
        }
        if(check && num > 1){
            System.out.println("The number is prime");
        }else {
            System.out.println("The number is not prime");
        }


        /*7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use
another for loop to print the days (Days 1 -7) for each week. */

        for (int i = 1; i <= 4; i++) {
            System.out.println("Week" + i + "\n");

            for (int j = 1; j <= 7; j++) {
                System.out.println("Day" + j);
            }
        }


        /*8.Write a program thats check if the word is a palindrome or not. hint: A
string is said to be a palindrome if it is the same if we start reading it from
left to right or right to left. */

        Scanner input = new Scanner(System.in);
        System.out.println("Please a word: ");
        String word = input.nextLine();
        String reverse = "";

        for(int i = word.length() - 1; i >= 0 ; i--){
            reverse = reverse + word.charAt(i);
        }
        System.out.println("The reverese word: " + reverse);
        if(word.equalsIgnoreCase(reverse)){
            System.out.println("The word is the palindrome");
        }else {
            System.out.println("The word is not the palindrome");
        }






















    }

}

