package sortedlist;

import java.util.ArrayList;

public class SortedList {

    private ArrayList<String> list;

    public SortedList() {
        list = new ArrayList<>();
    }

    public void add(String value) {
        int index = findInsertPosition(value);
        list.add(index, value);
    }

    public int binarySearch(String target) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = list.get(mid).compareTo(target);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -(low + 1);
    }


    private int findInsertPosition(String value) {
        int result = binarySearch(value);
        if (result >= 0) {
            return result;
        }
        return -(result + 1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(i).append(": ").append(list.get(i)).append("\n");
        }
        return sb.toString();
    }
}