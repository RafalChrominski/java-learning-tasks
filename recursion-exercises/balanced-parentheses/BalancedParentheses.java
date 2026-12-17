public class BalancedParentheses {

    public static boolean isBalanced(char[] chars, int balance, int index) {
        if (balance < 0) {
            return false;
        }
        if (index == chars.length) {
            return balance == 0;
        }

        if (chars[index] == '(') {
            balance++;
        } else if (chars[index] == ')') {
            balance--;
        }

        return isBalanced(chars, balance, index + 1);
    }

    public static void main(String[] args) {
        char[][] testCases = {
                {'(', '(', ')', '(', ')', ')'},
                {'(', '(', '(', ')', ')', ')'},
                {'(', ')', '(', ')', '(', ')'},
                {'(', '(', ')'},
                {'(', ')', ')', '('},
                {')', '('},
                {}
        };

        for (char[] test : testCases) {
            System.out.println("\"" + new String(test) + "\" -> " + isBalanced(test, 0, 0));
        }
    }
}
