
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        TreeMap<Integer, ArrayList<Integer>> map = new TreeMap<>();

        Queue<Node> queue = new LinkedList<>();
        Queue<Integer> hdQueue = new LinkedList<>();

        queue.add(root);
        hdQueue.add(0);

        while (!queue.isEmpty()) {

            Node current = queue.poll();
            int hd = hdQueue.poll();

            map.putIfAbsent(hd, new ArrayList<>());
            map.get(hd).add(current.data);

            if (current.left != null) {
                queue.add(current.left);
                hdQueue.add(hd - 1);
            }

            if (current.right != null) {
                queue.add(current.right);
                hdQueue.add(hd + 1);
            }
        }

        for (ArrayList<Integer> column : map.values()) {
            result.add(column);
        }

        return result;
    }
}
