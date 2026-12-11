
class Solution {
    public ArrayList<String> generateIp(String s) {
        ArrayList<String> result = new ArrayList<>();

        // A valid IP needs at least 4 and at most 12 digits
        if (s.length() < 4 || s.length() > 12) {
            return result;
        }

        backtrack(s, 0, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(String s, int index, int parts,
                           ArrayList<String> current,
                           ArrayList<String> result) {

        // All 4 IP segments are created
        if (parts == 4) {
            if (index == s.length()) {
                result.add(String.join(".", current));
            }
            return;
        }

        // Try segment lengths: 1, 2, and 3
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String part = s.substring(index, index + len);

            // Leading zero is not allowed
            if (part.length() > 1 && part.charAt(0) == '0') {
                continue;
            }

            // Segment value must be between 0 and 255
            int num = Integer.parseInt(part);

            if (num > 255) {
                continue;
            }

            current.add(part);

            backtrack(s, index + len, parts + 1,
                      current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
