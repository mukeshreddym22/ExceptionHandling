import java.util.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Main m = new Main();
        System.out.println(m.getMinimumString("26547"));

    }



    public String getMinimumString(String s_id) {
        List<Character> list = new ArrayList<>();

        for (char c : s_id.toCharArray()) {
            list.add(c);
        }

        boolean changed = true;

        while (changed) {
            changed = false;
            int n = list.size();
            int indexToModify = -1;

            // Find the first digit that can be incremented to improve lexicographical order
            for (int i = 0; i < n - 1; i++) {
                if (list.get(i) > list.get(i + 1)) {
                    indexToModify = i;
                    break;
                }
            }

            if (indexToModify == -1) {
                break; // No further improvements possible
            }

            // Increment the selected digit
            char incrementedChar = (char) (Math.min(list.get(indexToModify) - '0' + 1, 9) + '0');

            // Remove the original digit
            list.remove(indexToModify);

            // Find the best position to reinsert
            int insertPos = 0;
            while (insertPos < list.size() && list.get(insertPos) <= incrementedChar) {
                insertPos++;
            }

            list.add(insertPos, incrementedChar);
            changed = true;
        }

        // Convert list back to a string
        StringBuilder result = new StringBuilder();
        for (char c : list) {
            result.append(c);
        }


        return result.toString();
    }
}