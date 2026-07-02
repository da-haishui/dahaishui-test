import java.util.Arrays;

public class ArrayTask2 {
    public static void main(String[] args) {
        double[] array = new double[]{1.1, 1.2, 1.3, 1.4, 1.5};
        System.out.println(Arrays.toString(array));
        findAndCal(array);
    }

    public static void findAndCal(double[] array) {
        double sum = 0.0;
        double min = array[0];
        double max = array[0];
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
            if (min > array[i]) {
                min = array[i];
            }
            if (max < array[i]) {
                max = array[i];
            }
        }
        System.out.println("总价:" + sum);
        System.out.println("平均价:" + sum / array.length);
        System.out.println("最小值:" + min);
        System.out.println("最大值:" + max);
    }
}
