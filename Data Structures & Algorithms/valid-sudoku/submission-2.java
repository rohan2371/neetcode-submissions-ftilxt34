class Solution {
    public boolean isValidSudoku(char[][] board) {
    

        // check col
        for(int row=0;row<9;row++){
            Set<Character>st = new HashSet<>();
            for(int i=0;i<9;i++){
                if(board[row][i] == '.')
                    continue;
                if(st.contains(board[row][i]))
                    return false; 
                st.add(board[row][i]);
            }
        }
        // check row
        for(int col=0;col<9;col++){
            Set<Character>seen = new HashSet<>();
            for(int i=0;i<9;i++){
                if(board[i][col] == '.')
                    continue;
                if(seen.contains(board[i][col]))
                    return false;
                seen.add(board[i][col]);
            }
        }

        // check squares
        for(int squares=0;squares<9;squares++){
            Set<Character> seen = new HashSet<>();
            for(int i=0;i<3;i++){
                for(int j=0;j<3;j++){
                    int row = (squares/3)*3 + i;
                    int col = (squares%3)*3 + j;

                    if(board[row][col] == '.')
                        continue;
                    if(seen.contains(board[row][col]))
                        return false;
                    seen.add(board[row][col]);
                }
            }
        }

        return true;

    }

    
}
