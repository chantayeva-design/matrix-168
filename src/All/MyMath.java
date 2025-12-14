package All;

public class MyMath {
//    static int a=36;
//    static int b=23;

    static int min(int a, int b) {
        int min = 0;
        if (min < a && a < b) {
            min = a;
        } else if (min < b && b < a) {
            min = b;
        }
        return min;
    }


    static int max(int a, int b) {
        int max;
        if (a > b) {
            max = a;
        } else {
            max = b;
        }
        return max;
    }

    static int factorial(int a) {
        int reqem = 1;
        for (int i = 1; i <= a; i++) {
            reqem *= i;
        }
        return reqem;
    }

    static int stepen(int a, int n) {

        for (int i = 1; i <= n; i++) {
            a *= n;
        }
        return a;
    }

    static int sqrt(int d) {

        for (int i = 1; i * i <= d; i++) {
            if (i * i == d) {
                return i;
            }

        }
        return -1;
    }
}

