public class AdjacentDuplicateRemover {

    public static int[] removeDuplicates(int[] array, int index) {
        if (array.length == 0) {
            return new int[0];
        }
        if (index == array.length - 1) {
            return new int[]{array[index]};
        }

        int[] rest = removeDuplicates(array, index + 1);

        if (array[index] == rest[0]) {
            return rest;
        } else {
            int[] result = new int[rest.length + 1];
            result[0] = array[index];
            for (int j = 1; j <= rest.length; j++) {
                result[j] = rest[j - 1];
            }
            return result;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 1, 2, 2, 2, 3, 1, 1, 4, 4};
        int[] result = removeDuplicates(numbers, 0);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
