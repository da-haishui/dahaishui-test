public class SanMuYunSuan {
    public static void main(String[] args) {
        int m = 1;
        int n = 2;
        int j = 3;
        System.out.println(j > (m > n ? m : n) ? j : m > n ? m : n);

    }
}
