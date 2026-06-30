public class ArrayDemo1
{

//    数组反转Demo
    public static void main(String[] args) {
int[] arr=new int[]{1,2,3,4,5,6};
deArray(arr);
    }
//    设计一个方法，使数组反转
    public static void deArray(int[] arr){
        for(int i=0;i<arr.length/2;i++){
            int temp=arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-1-i]=temp;
        }
//        遍历测试
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+"\t");
//        }

//        增强for测试
        boolean first=true;
        for(int num:arr){
//逗号用单引号时，识别为字符，逗号在ascii表为44，num使之强转
//            System.out.println(num+',');
//制表符分割
//            System.out.print(num+"\t");

            if(!first){
                System.out.print(",");
            }
            System.out.print(num);
            first=false;
        }
    }
}
