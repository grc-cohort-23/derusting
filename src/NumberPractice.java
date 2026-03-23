public class NumberPractice {
  public static void main(String args[]) {
    // Create a float with a negative value and assign it to a variable
    float y = -3.5f;
    // Create an int with a positive value and assign it to a variable
    int x = 10;
    

    
    
    


    // Use the modulo % operator to find the remainder when the int is divided by 3
    int remainder = x % 3;
    System.out.println(remainder);
    // Use the modulo % operator to determine whether the number is even
    // (A number is even if it has a remainder of zero when divided by 2)
    // Use an if-else to print "Even" if the number is even and "Odd"
    // if the number is odd.

    if (x % 2 == 0) {
      System.out.println("Even");
    } else {
      System.out.println("odd");
    }

    // Divide the number by another number using integer division

    int dividedNumber = x / 3;
    System.out.println(dividedNumber);

    /*
     * Reminder!
     * 
     * When dividing ints, the result is rounded down.
     * Example: 
     * 7 / 3 = 2 when performing int division
     */

  }
}
