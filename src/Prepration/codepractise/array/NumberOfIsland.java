package Prepration.codepractise.array;

public class NumberOfIsland {
    public static void main(String[] args) {
      char[][]  grid = {
              {'1','1','1','1','0'},
              {'1','1','0','1','0'},
              {'1','1','0','0','0'},
              {'0','0','0','0','0'}
      };
      int total = navigate(grid);
        System.out.println("Total num: "+ total);
    }

    private static int navigate(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int island = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if(grid[i][j] == '1'){
                    dfsTraverse(grid, i, j);
                    island++;
                }
            }
        }
        return island;
    }

    private static void dfsTraverse(char[][] grid, int i, int j) {
        if (i < 0 || i > grid.length - 1 || j < 0 || j > grid[0].length
                || grid[i][j] == '2' || grid[i][j] == '0')
            return;
        grid[i][j] = '2';
        dfsTraverse(grid, i+1, j);
        dfsTraverse(grid, i-1, j);
        dfsTraverse(grid, i, j+1);
        dfsTraverse(grid, i, j-1);
    }

}
