import java.util.HashMap;
import java.util.Map;

public class Counter {
    static void main(String[] args) {

        int[] numbers = new int[100];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 10) + 1;
        }

        Map<Integer, Integer> countMap = new HashMap<>();


        for (int i = 1; i <= 10; i++) {
            countMap.put(i, 0);
        }


        for (int num : numbers) {
            countMap.put(num, countMap.get(num) + 1);
        }


        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " встречается " + countMap.get(i) + " раз");
        }

    }
}
