import java.util.Arrays;

public class ArrayTask7 {
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 4, 5};
        System.out.println(Arrays.toString(removeDuplicate(array)));

    }

    public static int[] removeDuplicate(int[] arr) {
        int[] result;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
        }
        int countArr = 1;
        boolean flag = false;
        int[] newArr = new int[arr.length - count];
        newArr[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            for (int j = 0; j < countArr; j++) {
                flag = false;
                if (arr[i] == newArr[j]) {
                    flag = true;
                }
            }
            if (!flag) {
                newArr[countArr] = arr[i];
                countArr++;

            }

        }
        return newArr;
    }
}
