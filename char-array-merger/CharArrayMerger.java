public class CharArrayMerger {
    public static void main(String[] args) {
        char[] firstArray = {'a', 'b', 'c', 'a', 'b', 'c'};
        char[] secondArray = {'1', '2', '3', '1', '2', '3'};

        System.out.println(mergeAlternating(firstArray, secondArray));
    }

    public static char[] mergeAlternating(char[] firstArray, char[] secondArray) {
        int totalLength = firstArray.length + secondArray.length;
        char[] mergedArray = new char[totalLength];

        int index1 = 0;
        int index2 = 0;

        for (int i = 0; i < mergedArray.length; i++) {
            if (i % 2 == 0 && index1 < firstArray.length) {
                mergedArray[i] = firstArray[index1];
                index1++;
            } else if (index2 < secondArray.length) {
                mergedArray[i] = secondArray[index2];
                index2++;
            } else {
                mergedArray[i] = firstArray[index1];
                index1++;
            }
        }

        return mergedArray;
    }
}
