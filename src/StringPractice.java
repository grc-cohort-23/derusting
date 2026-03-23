import java.util.*;
public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String name = "Yousif";

    // Find the length of the string
    int length = name.length();
    System.out.println(length);
  


    // Concatenate (add) two strings together and reassign the result
    name = name + " Sultan";
    // Find the value of the character at index 3
    char ch = name.charAt(3);
    System.out.println(ch);


    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    boolean hasABC = name.contains("abc");
    System.out.println(hasABC);

    // Iterate over the characters of the string, printing each one on a separate line
    for (int i = 0; i < name.length(); i++) {
      System.out.println(name.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    ArrayList<String> list = new ArrayList<>();


    // Add multiple strings to the List (OK to do one-by-one)
    list.add("Adam");
    list.add("Abdul");
    list.add("Maadh");

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String joined = String.join(", ", list);
    System.out.println(joined);

    // Check whether two strings are equal
    String a = "one";
    String b = "one";
    System.out.println(a.equals(b));

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
