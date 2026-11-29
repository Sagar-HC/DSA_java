public class ratmaze {
    
    public static boolean isSafe(int maze[][],int path[][],int i,int j,int n){
        return i>=0 && j>=0 && i<n && j<n && maze[i][j] == 1 && path[i][j] == 0;
    }

    public static boolean ratmazeSoln(int maze[][],int mazeAns[][],int i , int j,int n){
        if(!isSafe(maze,mazeAns,i,j,n)){
               return false;  
         }
        mazeAns[i][j] =1;


        //end case
        if(i == n-1 && j == n-1){
            return true;
        }else{
            if(ratmazeSoln(maze, mazeAns, i+1, j, n))return  true;
            if(ratmazeSoln(maze, mazeAns, i-1, j, n))return  true;
            if(ratmazeSoln(maze, mazeAns, i, j-1, n))return  true;
            if(ratmazeSoln(maze, mazeAns, i, j+1, n))return true;
        
        }

        mazeAns[i][j] = 0;
        return false;
       
}
        
    
    public static void main(String[] args) {
        int maze[][] = {{1,0,0,0},
                        {1,1,0,1},
                        {0,1,0,0},
                        {1,1,1,1}};
        int n = maze.length;

        int mazeAns[][] = new int[n][n];


        if (ratmazeSoln(maze, mazeAns, 0, 0, n)) {
    for (int r = 0; r <n; r++) {
        for (int c = 0; c < n; c++) {
            System.out.print(mazeAns[r][c] + " ");
        }
        System.out.println();
    }
} else {
    System.out.println("No path exists");
}
    }
}
