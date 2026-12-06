
import java.util.*;

class Solution {
    public void sortByLength(String[] arr) {

        Arrays.sort(arr, (a, b) -> 
            Integer.compare(a.length(), b.length())
        );

    }
}
