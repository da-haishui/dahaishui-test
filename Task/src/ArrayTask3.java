import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayTask3 {
    public static void main(String[] args) {
        int[] array = new int[]{1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(array));
        doubleIntArray(array);
        System.out.println(Arrays.toString(array));
    }

    public static void doubleIntArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * 2;
        }
    }
}
