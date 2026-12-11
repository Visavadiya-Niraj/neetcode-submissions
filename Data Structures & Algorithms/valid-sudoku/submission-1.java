class Solution {
    public boolean isValidSudoku(char[][] board) {
        java.util.HashSet<Character>[] row = new java.util.HashSet[9];
        java.util.HashSet<Character>[] column = new java.util.HashSet[9];
        java.util.HashSet<Character>[] box = new java.util.HashSet[9];
        for(int k=0; k<9; k++) {
            row[k] = new java.util.HashSet<>();
            column[k] = new java.util.HashSet<>();
            box[k] = new java.util.HashSet<>();
        }
        for(int i=0; i<9; i++) {
            for(int j=0; j<9; j++) {
                char value = board[i][j];
                if(value == '.') {
                    continue;
                }
                int boxIndex = (i / 3) * 3 + (j / 3);
                if(!row[i].add(value) || !column[j].add(value) || !box[boxIndex].add(value)) {
                    return false;
                }
            }
        }
        return true;
    }
}
