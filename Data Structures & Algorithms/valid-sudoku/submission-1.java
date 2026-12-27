class Solution {
    public boolean isValidSudoku(char[][] board) {
        final Map<Integer, Set<Character>> rowToElements = new HashMap<>();
        final Map<Integer, Set<Character>> colToElements = new HashMap<>();
        final Map<String, Set<Character>> boxToElements = new HashMap<>();

        for (int row=0; row < 9; row++) {
            for (int col=0; col < 9; col++) {
                char cur = board[row][col];

                if (cur == '.') {
                    continue;
                }

                // Add to row
                rowToElements.putIfAbsent(row, new HashSet<>());
                if (rowToElements.get(row).contains(cur)) {
                    // fail - this row already had the char
                    return false;
                }



                // Add to col
                colToElements.putIfAbsent(col, new HashSet<>());
                if (colToElements.get(col).contains(cur)) {
                    // fail - this col already had the char
                    return false;
                }
                

                // Add to box
                int boxIdxRow = row / 3;
                int boxIdxCol = col / 3;
                int[] boxKeyArr = new int[]{boxIdxRow, boxIdxCol};
                String boxKey = Arrays.toString(boxKeyArr);

                boxToElements.putIfAbsent(boxKey, new HashSet<>());
                if (boxToElements.get(boxKey).contains(cur)) {
                    // fail - this box already had the char
                    return false;
                }
                       
                rowToElements.get(row).add(cur);
                colToElements.get(col).add(cur);
                boxToElements.get(boxKey).add(cur);
            }
        }

        return true;



        // [2, 5]
        // row 2
        // column 5
        // each box is 3x3
        // you are in box row / 3 = 0
        // column / 3 = 1
        // box key -> [0, 1]

        // [0,0] ->
        // [0,1] -> 

        // input [8,8] -> box [2, 2]
        


        // Map colums -> { [0]-> [], [1], [2]}
        // Map rows -> { 0,1, [2]}
        // Map boxes -> { "[0,0]"->count, }



    }


}
