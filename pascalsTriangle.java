


import java.util.ArrayList;
import java.util.List;

public class pascalsTriangle {

    public static void main(String[] args) {

        int num = 6;
        List<List<Integer>> res = generate(num);
        System.out.println(res);

    }

    private static List<List<Integer>> generate(int numRow) {

        List<List<Integer>> result = new ArrayList<>();

        if (numRow == 0)
            return result;

        // first row
        List<Integer> firstRow = new ArrayList<>();
        firstRow.add(1);
        result.add(firstRow);

        if (numRow == 1)
            return result;

        for (int i = 1; i < numRow; i++) {
            List<Integer> prevRow = result.get(i - 1);

            // start the next row
            ArrayList<Integer> row = new ArrayList<>();
            // first element of all sublist is 1
            row.add(1);

            for (int j = 0; j < i - 1; j++) {
                row.add(prevRow.get(j) + prevRow.get(j + 1));
            }

            row.add(1);

            result.add(row);
        }

        return result;
    }

}