public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] array = {"", "", "", ""};

    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    array[0] = "one";
    array[1] = "two";
    array[2] = "three";
    array[3] = "four";


    // Get the value of the array at index 2
    System.out.println(array[2]);
    
    int len = array.length;
    
    // Get the length of the array
    System.out.println(len);
    

    // Iterate over the array using a traditional for loop and print out each item
    for (int i = 0; 0 < array.length; i++) {
      System.out.println(array[i]);

    }
    // Iterate over the array using a for-each loop and print out each item
    for (String item : array) {
      System.out.println(item);
    }
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
