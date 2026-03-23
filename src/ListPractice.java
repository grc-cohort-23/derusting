import java.util.List;
import java.util.ArrayList;
import java.util.*;
public class ListPractice {


  public static void main(String[] args) {
    // Create an empty ArrayList of Strings and assign it to a variable of type List
    List<String> list = new ArrayList<>();
    // Add 3 elements to the list (OK to do one-by-one)
    list.add("one");
    list.add("two");
    list.add("three");



    // Print the element at index 1
    System.out.println(list.get(1));

    // Replace the element at index 1 with a new value
    list.set(1,"two.2");
    // (Do not insert a new value. The length of the list should not change)

    // Insert a new element at index 0 (the length of the list will change)
    list.add(0, "zero");
    // Check whether the list contains a certain string
    
    boolean exists = list.contains("two.2");

    System.out.println(exists);

    // Iterate over the list using a traditional for-loop.
    for (int i = 0; 0 < list.size(); i++) {
      System.out.println( i +  " ,"  + list.get(i));
    }
    // Print each index and value on a separate line
    //answer included in for loop -Yousif Sultan
    // Sort the list using the Collections library
    Collections.sort(list);
    System.out.println(list);

    // Iterate over the list using a for-each loop
    for (String item : list) {
      System.out.println(item);
    }
    // Print each value on a second line
    //answer in for each loop -Yousif Sultan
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