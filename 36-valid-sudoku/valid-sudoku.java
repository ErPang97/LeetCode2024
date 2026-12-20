class Solution {
    /**
    P:
      - Given:
        - a char[][] array called board representing a sudoku board
            - each cell could be a 1-9 or '.' if no number there
      - Want:
        - a boolean checking for if the sudoku board is valid
            - recall:  
                - each row must contain digits 1-9 without repetition
                - each col must contain digits 1-9 w/o rep
                - each of the nine 3 by 3 boxes muset contain digits
                1-9 without rep
    E:
        - the examples are pretty clear since sudoku is clear for me
    D:
        - immediate approach I'm thinking is using a map to keep track of all 
        possible cells a given cell cannot overlap with (arc constraints)
    A:
    brute force approach
        for i in row indices
            for j in col indices
                if board(i, j) == ".":
                    skip this cell

                // iterate first through those in same column
                for k in row indices:
                    if board(k, j) == board(i, j) and i != j
                        return false

                // iterate then for same row
                for k in col indices:
                    if board(i, k) == board(i, j) and k != j
                        return false

                // finally iterate for same box
                i % 3 == 0 -> row indices are 0, 1, 2
                i % 3 == 1 -> row indices are 3, 4, 5
                i % 3 == 2 -> row indices are 6, 7, 8 
                -- similar for j
                    return false if (k, l) shares same char

    - this could work but is cumbersome and slow. can we improve upon this?
        - observation, there are 9 rows, 9 columns, and 9 3 by 3 boxes
        - what if we used 3 lists of size 9, for the rows, the cols and the 3 by 3 boxes
        - we can iterate through the cells once, and for each row, col, and box, 
        check first if the number we're about to add, has appeared in the respective row, col
        or box. if it hasn't, we're in the clear as we'll not visit this cell again. so add the number
        to the respective 
            - however, if it has return false
    C:
     */
    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> numsSeenInRowI = new ArrayList<>();
        List<Set<Character>> numsSeenInColJ = new ArrayList<>();
        List<Set<Character>> numsSeenInBoxK = new ArrayList<>();

        for (int i = 0; i < board.length; i++) {
            numsSeenInRowI.add(new HashSet<>());
            numsSeenInColJ.add(new HashSet<>());
            numsSeenInBoxK.add(new HashSet<>());
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                char c = board[i][j];
                if (c == '.') { // ignore empty spots
                    continue;
                }

                int boardIndex = (i/3)*3 + (j/3);
                if (numsSeenInRowI.get(i).contains(c)) {
                    return false;
                }
                numsSeenInRowI.get(i).add(c);

                if (numsSeenInColJ.get(j).contains(c)) {
                    return false;
                }
                numsSeenInColJ.get(j).add(c);


                if (numsSeenInBoxK.get(boardIndex).contains(c)) {
                    return false;
                }
                numsSeenInBoxK.get(boardIndex).add(c);

            }
        }

        return true;
    }
}