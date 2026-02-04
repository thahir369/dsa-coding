package arrays;


import java.util.Arrays;
import java.util.List;

public class Q5 {

    public static void main(String[] args) {

        //Find second-largest number
        //Best approach is sort it and get index of N-1
        int a[] = {855, 450, 132, 359, 233, 825, 604, 481, 262, 337, 720, 525, 652, 300, 906, 219, 926, 906, 293, 864, 817, 498, 30, 639, 661};

        foo(a);

    }

    public static void foo(int a[]) {
        int l1 = Integer.MIN_VALUE;
        int l2 = Integer.MIN_VALUE + 1;
        int l3 = Integer.MIN_VALUE + 2;

        for (int i = 0; i < a.length; i++) {
            if (a[i] > l1) {
                l3 = l2;
                l2 = l1;
                l1 = a[i];
            }
            if (a[i] > l2 && a[i] < l1) {
                l3 = l2;
                l2 = a[i];
            }
            if (a[i] > l3 && a[i] < l2) {
                l3 = a[i];
            }
        }
        System.out.println(l3);
    }

}
