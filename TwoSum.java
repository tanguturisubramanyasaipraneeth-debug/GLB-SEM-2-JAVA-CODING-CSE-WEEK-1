import java.util.*;
public class TwoSum {
  public static void main(String[] args) {
    int[] a = {11, 2, 15, 7};
    int target = 9;
    Map<Integer, Integer> idx = new HashMap<>();  // value->index
    for (int i = 0; i < a.length; i++) {
      int need = target - a[i];
      if (idx.containsKey(need)) {
        System.out.println("indices " + idx.get(need) + " and " + i);
        break;
      }
      idx.put(a[i], i);                  // remember value
    }
  }
}