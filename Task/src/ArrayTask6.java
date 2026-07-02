public class ArrayTask6 {
    public static void main(String[] args) {
        int[] array = {2, 3, 5, 5, 7, 7, 8, 9, 9};
        countArray(array);
    }

    public static void countArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            int count = 0;
            for (int j = 0; j < array.length; j++) {
                if (array[i] == array[j]) {
                    count++;
                }
            }
            System.out.println("数字" + array[i] + "出现了" + count + "次");
        }
    }
}
