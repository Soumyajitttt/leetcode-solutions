/*
 * Problem #79: Word Search
 * Difficulty: Medium
 *
 * ----- Description -----
 *
 * Given an m x n grid of characters board and a string word, return true if word exists in the grid.
 * 
 * The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once.
 * 
 *  
 * Example 1:
 * 
 * Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
 * Output: true
 * 
 * 
 * Example 2:
 * 
 * Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
 * Output: true
 * 
 * 
 * Example 3:
 * 
 * Input: board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
 * Output: false
 * 
 * 
 *  
 * Constraints:
 * 
 * 
 * 	m == board.length
 * 	n = board[i].length
 * 	1 <= m, n <= 6
 * 	1 <= word.length <= 15
 * 	board and word consists of only lowercase and uppercase English letters.
 * 
 * 
 *  
 * Follow up: Could you use search pruning to make your solution faster with a larger board?
 *
 * ----- Solution -----
 */

class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;

        for(int i = 0; i < m; i++)
            for(int j = 0; j < n; j++)
                if(word.charAt(0) == board[i][j] && find(board, word, i, j, 0, m, n))
                    return true;

        return false;
    }

    public boolean find(char[][] board, String word, int i, int j, int k, int m, int n) {

        if(i >= m || i < 0 || j >= n || j < 0 ||
           board[i][j] != word.charAt(k) || board[i][j] == '$')
            return false;

        if(k == word.length() - 1) return true;

        char temp = board[i][j];
        board[i][j] = '$';

        boolean found = (
            find(board, word, i+1, j, k+1, m, n) ||
            find(board, word, i-1, j, k+1, m, n) ||
            find(board, word, i, j+1, k+1, m, n) ||
            find(board, word, i, j-1, k+1, m, n)
        );

        board[i][j] = temp;

        return found;
    }
}