
class Solution {
    public String removeComments(String s) {
        StringBuilder result = new StringBuilder();

        boolean inLineComment = false;
        boolean inBlockComment = false;

        char quote = 0;
        boolean escaped = false;

        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            char next = (i + 1 < n) ? s.charAt(i + 1) : '\0';

            // Handle single-line comment
            if (inLineComment) {

                // Actual newline
                if (ch == '\n') {
                    inLineComment = false;
                    continue;
                }

                // Windows newline
                if (ch == '\r') {
                    inLineComment = false;
                    if (next == '\n') {
                        i++;
                    }
                    continue;
                }

                // Literal \n sequence
                if (ch == '\\' && next == 'n') {
                    inLineComment = false;
                    i++;
                    continue;
                }

                continue;
            }

            // Handle multi-line comment
            if (inBlockComment) {
                if (ch == '*' && next == '/') {
                    inBlockComment = false;
                    i++;
                }
                continue;
            }

            // Preserve quoted strings and characters
            if (quote != 0) {
                result.append(ch);

                if (escaped) {
                    escaped = false;
                } else if (ch == '\\') {
                    escaped = true;
                } else if (ch == quote) {
                    quote = 0;
                }

                continue;
            }

            // Start quoted string or character
            if (ch == '"' || ch == '\'') {
                quote = ch;
                result.append(ch);
            }

            // Start single-line comment
            else if (ch == '/' && next == '/') {
                inLineComment = true;
                i++;
            }

            // Start multi-line comment
            else if (ch == '/' && next == '*') {
                inBlockComment = true;
                i++;
            }

            // Normal character
            else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
