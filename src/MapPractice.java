import java.util.HashMap;
import java.util.Map;


public class MapPractice {
  public static void main(String[] args) {
    // Create a HashMap with String keys and Integer values and
    HashMap<String, Integer> map = new HashMap<>();
    

    // assign it to a variable of type Map
    Map<String, Integer> Map = new HashMap<>();

    
    // Put 3 different key/value pairs in the Map
    Map.put("one", 1);
    Map.put("two", 2);
    Map.put("three", 3);

    // (it's OK to do this one-by-one)

    // Get the value associated with a given key in the Map
    System.out.println(Map.get("one"));

    // Find the size (number of key/value pairs) of the Map
    System.out.println(Map.size());

    // Replace the value associated with a given key (the size of the Map shoukld not change)
    Map.put("three", 4);

    // Check whether the Map contains a given key
    Map.containsKey("two");

    // Check whether the Map contains a given value
    Map.containsValue(2);


    // Iterate over the keys of the Map, printing each key
    for (String key : Map.keySet()) {
      System.out.println(key);
    }

    // Iterate over the values of the map, printing each value
    for (int value : Map.values()) {
      System.out.println(value);
    }

    // Iterate over the entries in the map, printing each key and value
    for (Map.Entry<String, Integer> entry : Map.entrySet()) {
      System.out.println(entry.getKey() + "->" + entry.getValue());
    }

    /*
     * Usage tip!
     * 
     * Maps are great when you want a specific key to value mapping.
     * Example: The key could be a person's name, and the value could be their phone number
     * 
     * However if your keys are simple ascending 0-indexed integers with no gaps
     * (0, 1, 2, 3, 4...) then an array or List is likely a better choice.
     * Example: If you want to store the order of songs in a playlist.
     * 
     * If you're finding that you're just wanting to store unordered values and the keys
     * are unimportant, a Set may be a better choice.
     * Example: If you want to hold the student ID numbers of everyone in a course,
     * and you don't care about any ordering.
     */
  }
}
