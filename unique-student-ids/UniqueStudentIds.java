import java.util.concurrent.ThreadLocalRandom;

public class UniqueStudentIds {
    public static void main(String[] args) {
        int[] studentIds = new int[ThreadLocalRandom.current().nextInt(20, 101)];

        generateIds(studentIds);
        while (!areIdsUnique(studentIds)) {
            generateIds(studentIds);
        }

        sortIds(studentIds);
        greetStudents(studentIds);
    }

    public static void generateIds(int[] studentIds) {
        for (int i = 0; i < studentIds.length; i++) {
            studentIds[i] = ThreadLocalRandom.current().nextInt(1, 40001);
        }
    }

    public static boolean areIdsUnique(int[] studentIds) {
        int[] occurrences = new int[40001];
        for (int i = 0; i < studentIds.length; i++) {
            occurrences[studentIds[i]]++;
        }
        for (int i = 0; i < occurrences.length; i++) {
            if (occurrences[i] > 1) {
                return false;
            }
        }
        return true;
    }

    public static void sortIds(int[] studentIds) {
        for (int i = 0; i < studentIds.length - 1; i++) {
            for (int j = i + 1; j < studentIds.length; j++) {
                if (studentIds[i] > studentIds[j]) {
                    int temp = studentIds[i];
                    studentIds[i] = studentIds[j];
                    studentIds[j] = temp;
                }
            }
        }
    }

    public static void greetStudents(int[] studentIds) {
        for (int i = 0; i < studentIds.length; i++) {
            System.out.println("Hello, s" + studentIds[i] + "!");
        }
    }
}
