
class Solution {
    public String finalStr(String txt, String pat) {
        StringBuilder sb = new StringBuilder();
        int m = pat.length();

        for (char ch : txt.toCharArray()) {
            sb.append(ch);

            if (sb.length() >= m) {
                boolean match = true;
                int start = sb.length() - m;

                for (int j = 0; j < m; j++) {
                    if (sb.charAt(start + j) != pat.charAt(j)) {
                        match = false;
                        break;
                    }
                }

                if (match) {
                    sb.delete(start, sb.length());
                }
            }
        }

        return sb.toString();
    }
}
