class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        int boxSize = (int) Math.sqrt(n);

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                char num = board[i][j];

                if (num == '.') {
                    continue;
                }

                String row = num + " in row " + i;
                String col = num + " in col " + j;

                String box = num + " in box "
                           + (i / boxSize) + "-"
                           + (j / boxSize);

                if (!set.add(row) ||
                    !set.add(col) ||
                    !set.add(box)) {

                    return false;
                }
            }
        }

        return true;
    }
}