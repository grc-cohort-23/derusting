import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ListPractice {


  public static void main(String[] args) {
    // Create an empty ArrayList of Strings and assign it to a variable of type List
    List<String> strings = new ArrayList<String>();

    // Add 3 elements to the list (OK to do one-by-one)
    strings.add("Hello");
    strings.add("hello again");
    strings.add("null");

    // Print the element at index 1
    System.out.println(strings.get(1));

    // Replace the element at index 1 with a new value
    // (Do not insert a new value. The length of the list should not change)
    strings.set(1, "goodbye");

    // Insert a new element at index 0 (the length of the list will change)
    strings.add(0, "excuseme");

    // Check whether the list contains a certain string
    strings.contains("null");

    // Iterate over the list using a traditional for-loop.
    // Print each index and value on a separate line
    for(int i = 0; i<strings.size(); i++){
      System.out.println(strings.get(i));
    }

    // Sort the list using the Collections library
    Collections.sort(strings);
    // Iterate over the list using a for-each loop
    // Print each value on a second line
    for(String s : strings){
      System.out.println(s);
    }
    /*
     * Usage tip!
     * 
     * Use a traditional for-loop when you need to use the index or you need to iterate in an
     * unconventional order (e.g. backwards)
     * 
     * Otherwise, if you're iterating the in the conventional order and don't need the
     * index values a for-each loop is cleaner.
     */
  }
}