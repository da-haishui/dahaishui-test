import java.sql.SQLOutput;
import java.util.Arrays;

public class ArrayDemo2 {

    //学习Array中常见的几个方法
    public static void main(String[] args) {
        int[] arr = new int[]{1, 3, 2, 4, 5};
        int[] arr2 = {1, 2, 3, 4, 5};

//        数组的属性
//        数组长度
        System.out.println("数组长度" + arr.length);
//        toString()	返回地址字符串（无意义）	arr.toString() → "[I@15db9742"
        System.out.println("返回地址字符串" + arr.toString());
//hashCode()	返回哈希码	arr.hashCode() → 12345678
        System.out.println("返回哈希码" + arr.hashCode());
//getClass()	返回数组类型	arr.getClass() → class [I
        System.out.println("返回数组类型" + arr.getClass());
//equals()	比较地址（不是内容）	arr1.equals(arr2) → false（除非是同一个对象）
        System.out.println("比较地址" + arr.equals(arr2));
//clone()	浅拷贝	int[] arr2 = arr.clone();
//数组转换成字符串


// toString(arr)	返回数组的字符串表示	Arrays.toString(arr)
        System.out.println("返回数组的字符串表示" + Arrays.toString(arr));
//deepToString(arr)	多维数组的字符串表示	Arrays.deepToString(matrix)
//sort(arr)	排序（升序）	Arrays.sort(arr)
        Arrays.sort(arr);
        System.out.println("排序" + Arrays.toString(arr));
//parallelSort(arr)	并行排序（大数据量更快）	Arrays.parallelSort(arr)
//binarySearch(arr, key)	二分查找（必须先排序）	Arrays.binarySearch(arr, 5)
//equals(arr1, arr2)	比较两个数组是否相等	Arrays.equals(arr1, arr2)
//deepEquals(arr1, arr2)	比较多维数组是否相等	Arrays.deepEquals(m1, m2)
//fill(arr, value)	填充数组	Arrays.fill(arr, 0)
//copyOf(arr, newLength)	复制数组（指定新长度）	Arrays.copyOf(arr, 10)
//copyOfRange(arr, from, to)	复制部分数组	Arrays.copyOfRange(arr, 1, 4)
//hashCode(arr)	返回数组的哈希码	Arrays.hashCode(arr)
//deepHashCode(arr)	多维数组的哈希码	Arrays.deepHashCode(matrix)
//asList(arr)	数组转List	Arrays.asList(arr)
//stream(arr)	转为流（Java 8+）	Arrays.stream(arr)
//setAll(arr, generator)	用生成器填充	Arrays.setAll(arr, i -> i * 2)
//parallelPrefix(arr, op)	并行前缀运算	Arrays.parallelPrefix(arr, (x,y) -> x+y)
    }
}
