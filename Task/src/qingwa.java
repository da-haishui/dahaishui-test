public class qingwa {
    public static void main(String[] args) {
        int meter = 0;
        int count = 0;
        while (true) {
            count++;
            meter += 3;
            if (meter >= 7) {
                break;
            }
            meter -= 2;


        }
        System.out.println("第" + count + "天");

    }
}
