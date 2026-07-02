import java.lang.reflect.Array;

public class StudentManageSysDemo {

    public static void main(String[] args) {
        int[] scores = new int[]{85, 92, 78, 96, 88};
        String[] students = new String[]{"张三", "李四", "王五", "赵六", "钱七"};
        System.out.println("==========学生管理系统==========");
        System.out.println("[所有学生成绩]");
        printStudents(scores, students);
        System.out.println("=============================");
        System.out.println("[成绩统计]");
        studentScoreSta(scores, students);
        System.out.println("=============================");
        System.out.println("[最高分学生]");

        maxScore(scores, students);
        System.out.println("=============================");
        System.out.println("成绩排名(从高到低)");
        rankStudent(scores, students);


    }

    public static void printStudents(int[] scores, String[] students) {
        for (int i = 0; i < scores.length; i++) {
            System.out.print(students[i] + " :");
            System.out.print(scores[i] + ";");
            System.out.println();
        }
    }

    public static void studentScoreSta(int[] scores, String[] students) {

        int max = scores[0];
        int min = scores[0];
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
            if (scores[i] < min) {
                min = scores[i];
            }
            sum += scores[i];
        }
        System.out.println("最高分:" + max);
        System.out.println("最低分:" + min);
        System.out.println("平均分:" + ((float) sum / scores.length));

    }

    public static void maxScore(int[] scores, String[] students) {
        int max = scores[0];
        int index = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
                index = i;
            }

        }
        System.out.println(students[index] + " 同学,成绩:" + max + "分");
    }

    public static void rankStudent(int[] scores, String[] students) {

        int temp;
        String tempStr;
        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1 - i; j++) {
                if (scores[j] < scores[j + 1]) {
                    temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                    tempStr = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = tempStr;
                }
            }
        }
        for (int i = 0; i < scores.length; i++) {
            System.out.println("第" + (i + 1) + "名:" + students[i] + "  " + scores[i] + "分");
        }

    }

}
