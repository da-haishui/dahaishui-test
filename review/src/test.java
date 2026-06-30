public class test {
    public static void main(String[] args) {
//        打印100内质数
//        System.out.println("100内质数");
//        for(int i=2;i<=100;i++){
//            boolean isPrime =true;
//            for(int j=2;j<Math.sqrt(i);j++){
//                if(i%j==0){
//                    isPrime=false;
//                    break;
//                }
//            }
//            if(isPrime){
//                System.out.println(i);
//            }
//        }

//        打印99乘法表
//        System.out.println("九九乘法表");
//        for(int i=1;i<=9;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(j+"×"+i+"="+i*j +"\t" );
//            }
//            System.out.println();
//        }
//    }

        System.out.println(getMax(1,2));
        System.out.println(getMax(1,2,3));

        }

    //        方法重载
    public static int getMax(int a,int b){
        if(a>b){
            return a;
        }
        else {
            return b;
        }
    }

    public static int getMax (int a,int b,int c){
        return getMax(a,getMax(b,c));
    }
}
