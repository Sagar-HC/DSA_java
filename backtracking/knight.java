// public class knight {
//     public static boolean canMove(int n,int row , int col ){ 
//         //right L
//         if(row<=n-3 && col<=n-2){
//             return true;
//         }
//         //left L
//         if(row<=n-3 && col>=1){
//             return true;
//         }
//         if(row>=1 && col<=n-3){
//             return true;
//         }
//         if(row>=1 && col>=2){
//             return true;
//         }
//         return false;
//     }
    

//     public static void printAns(int ans[][],int n){
//         for(int i = 0 ; i<n-1;i++){
//             for(int j = 0; j<n-1;j++){
//                 System.out.print(ans[i][j]);

//             }System.out.println("");
//         }
//     }
    
//     public static void knightSolver( int n, int row , int col){
//         int count = 0;
//         int ans[][] = new int[n][n];
//         if((n*n)-1 == count){
//             printAns(ans, n);
//             return;
//         }
//         if(canMove( count, row, col) ){
//             count++;
//             ans[row][col] = count;

//             knightSolver( count, row+2, col+1);
//             knightSolver( count, row+2, col-1);
//             knightSolver( count, row-1, col+2);
//             knightSolver( count, row-1, col-2);
//         }
//     }

//     public static void main(String[] args) {
//         int n =8;
//         knightSolver(n, 0, 0);
//     }

// }

public class knight {

    // all 8 knight moves: (row change, col change)
    static int[] dr = {2, 2, -2, -2, 1, 1, -1, -1};
    static int[] dc = {1, -1, 1, -1, 2, -2, 2, -2};

    // FIX: check the cell you are ABOUT to move to
    public static boolean canMove(int[][] ans, int n, int row, int col) {
        return row >= 0 && row < n && col >= 0 && col < n && ans[row][col] == 0;
    }

    // FIX: loop to n, not n-1
    public static void printAns(int[][] ans, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%3d", ans[i][j]);
            }
            System.out.println();
        }
    }

    // FIX: ans and count are passed in, not created inside
    public static boolean knightSolver(int[][] ans, int n, int row, int col, int count) {
        ans[row][col] = count;              // place (count = this move's number)

        if (count == n * n) {               // FIX: all cells visited
            printAns(ans, n);
            return true;
        }

        for (int k = 0; k < 8; k++) {       // FIX: all 8 moves
            int nr = row + dr[k];
            int nc = col + dc[k];
            if (canMove(ans, n, nr, nc)) {
                if (knightSolver(ans, n, nr, nc, count + 1)) {
                    return true;            // solution found, keep the board as is
                }
            }
        }

        ans[row][col] = 0;                  // FIX: backtrack (undo)
        return false;
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] ans = new int[n][n];        // FIX: created once, shared by all calls
        if (!knightSolver(ans, n, 0, 0, 1)) {
            System.out.println("No solution");
        }
    }
}