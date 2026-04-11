package Lesson24;

public class MyStack {
    public static int[] arr = new int[10];
    public static int first = 0;

    public static void setArr(int num) {
        if (first < arr.length - 1) {
            arr[first] = num;
            first++;
        }

    }

    public static int get() {
        int value;
        if (first >= 0) {
            value = arr[first];
            first--;
            return value;
        }

        return 0;
    }

}

