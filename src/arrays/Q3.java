package arrays;

import java.util.HashMap;
import java.util.Map;

public class Q3 {

    public static void main(String[] args) {

        //find repeating number(1) and missing number(5)
        int a[] = {4, 3, 6, 2, 1, 1};

        foo(a);
    }

    public static void foo(int a[]) {
        int repeatingNumber = -1;
        int missingNumber = -1;

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < a.length; i++) {
            if (map.get(a[i]) != null) {
                repeatingNumber = a[i];
                break;
            } else {
                map.put(a[i], 1);
            }
        }

        for (int i = 0; i < a.length; i++) {
            if (map.get(i) == null) {
                missingNumber = i;
            }
        }

        System.out.println("repeating number :: " + repeatingNumber);
        System.out.println("missing number :: " + missingNumber);

    }
}
