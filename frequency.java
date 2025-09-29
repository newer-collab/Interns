import java.util.HashMap;
import java.util.Map;

public class frequency {
    public static void main(String[] args) {
        int[] array = {10, 5, 15, 10, 15, 10};
        int n = array.length;
        Frequency(array, n);
    }

    static void Frequency(int[] array, int n) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (map.containsKey(array[i])) {
                map.put(array[i], map.get(array[i]) + 1);
            } else {
                map.put(array[i], 1);
            }
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }
}
