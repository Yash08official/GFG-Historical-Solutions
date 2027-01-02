
class Solution {

    public int evaluateInfix(String[] arr) {
        int n = arr.length;

        int[] values = new int[n];
        char[] operators = new char[n];

        int vTop = 0;
        int oTop = 0;

        for (String token : arr) {

            // If token is a number
            if (Character.isDigit(token.charAt(0))) {
                values[vTop++] = Integer.parseInt(token);
            } 
            else {
                char curr = token.charAt(0);

                // Evaluate operators with higher or equal precedence
                while (oTop > 0 &&
                      (precedence(operators[oTop - 1]) > precedence(curr) ||
                      (precedence(operators[oTop - 1]) == precedence(curr)
                       && curr != '^'))) {

                    char op = operators[--oTop];

                    int b = values[--vTop];
                    int a = values[--vTop];

                    values[vTop++] = calculate(a, b, op);
                }

                operators[oTop++] = curr;
            }
        }

        // Evaluate remaining operators
        while (oTop > 0) {
            char op = operators[--oTop];

            int b = values[--vTop];
            int a = values[--vTop];

            values[vTop++] = calculate(a, b, op);
        }

        return values[0];
    }

    private int precedence(char op) {
        if (op == '^') {
            return 3;
        }

        if (op == '*' || op == '/') {
            return 2;
        }

        return 1;
    }

    private int calculate(int a, int b, char op) {

        switch (op) {
            case '+':
                return a + b;

            case '-':
                return a - b;

            case '*':
                return a * b;

            case '/':
                return Math.floorDiv(a, b);

            case '^':
                return power(a, b);
        }

        return 0;
    }

    private int power(int base, int exponent) {
        int result = 1;

        while (exponent > 0) {

            if ((exponent & 1) == 1) {
                result *= base;
            }

            exponent >>= 1;

            if (exponent > 0) {
                base *= base;
            }
        }

        return result;
    }
}
