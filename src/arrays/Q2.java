package arrays;

import java.util.HashMap;
import java.util.Map;

public class Q2 {


    public static void main(String[] args) {
        int a[] = {3, 1, 3, 3, 2};
        System.out.println(foo(a));
    }

    private static int foo(int a[]) {
        int n = a.length;
        int result = -1;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(a[i], map.get(a[i]) != null ? map.get(a[i]) + 1 : 1);
        }

        int n1=n/2;
        for(int k:map.keySet()){
            if(map.get(k)>n1){
                result=k;
                break;
            }
        }

        return result;
    }
}
