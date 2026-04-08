package Mentor.Lesson11;

public class SumArray extends Thread{
    private int[] array;
    private int start;
    private int end;
    private int ededCemi;

    public SumArray(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {
            ededCemi += array[i];
        }
        System.out.println(Thread.currentThread().getName() +
                " ededlerin cemi = " + ededCemi);
    }

    public int getEdedCemi() {
        return ededCemi;
    }
}
