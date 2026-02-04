package arrays;


public class Q4 {

    public static void main(String[] args) {

        //Stock Buy and Sell - Max one Transaction Allowed
        int a[] = {7, 10, 1, 3, 6, 9, 2};

        foo(a);
        foo2(a);

    }

    public static void foo(int a[]) {
        int result = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] - a[i] > result) {
                    result = a[j] - a[i];
                }
            }
        }
        System.out.println(result);
    }

    public static void foo2(int a[]) {
        int result = 0;
        int minPrice = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] < minPrice) {
                minPrice = a[i];
            }
            if (a[i] - minPrice > result) {
                result = a[i] - minPrice;
            }
        }
        System.out.println(result);
    }

}
