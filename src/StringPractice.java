public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String s = "Hello";
    // Find the length of the string
    int stringSize = s.length();
    // Concatenate (add) two strings together and reassign the result
    s = s+", sir.";
    // Find the value of the character at index 3
    s.charAt(3);

    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    s.contains("sir");

    // Iterate over the characters of the string, printing each one on a separate line
    for(int i = 0; i<stringSize; i++){
      System.out.println(s.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    String[] strings = new String[4];

    // Add multiple strings to the List (OK to do one-by-one)
    strings[0] = s;
    strings[1] = "Good Morning, sir";
    strings[2] = "Excuse me, sir";
    strings[3] = "Good bye, sir";

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String finals = String.join(", ", strings);
    // Check whether two strings are equal
    boolean isit = strings[0] == strings[1];
    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
