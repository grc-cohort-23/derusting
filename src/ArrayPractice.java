public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] strings = new String[4];

    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    strings[0] = "hello";
    strings[1] = "world";
    strings[3] = "good";
    strings[2] = "yes";

    // Get the value of the array at index 2
    String secondIndex = strings[2];

    // Get the length of the array
    int arrayLangthIs = strings.length;

    // Iterate over the array using a traditional for loop and print out each item
    for(int i = 0; i<arrayLangthIs; i++){
      System.out.println(strings[i]);
    }

    // Iterate over the array using a for-each loop and print out each item
    for(String s : strings){
      System.out.println(s);
    }
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
