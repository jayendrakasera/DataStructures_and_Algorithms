package RecursionBacktrackingAndMaze_Vid35;

import java.util.ArrayList;
import java.util.Arrays;

public class allPathPrint_6 {
    public static void main(String[] args) {
        boolean[][] baord = {{true, true, true},
                {true, true, true},
                {true, true, true}
        };

        int[][] path = new int[baord.length][baord[0].length];
        allPathsPrint("", baord, 0,0, path, 1);
    }
    static void allPathsPrint ( String p, boolean[][] maze, int r , int c, int[][] path, int step){
        if (r == maze.length -1 && c == maze[0].length-1){
            path[r][c]= step;
            for (int[] arr : path){
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }


        if (!maze[r][c] /* maze[r][c] == false */ ){
            return;
        }

        maze[r][c]= false;
        path[r][c]= step;

        if (r < maze.length -1){
            allPathsPrint(p + 'D' , maze , r+1, c, path, step+1);
        }

        if (c < maze[0].length-1){
            allPathsPrint(p + 'R', maze, r, c +1, path, step+1);
        }

        if (r > 0){
            allPathsPrint(p + 'U' , maze, r-1, c, path, step+1);
        }

        if (c > 0){
            allPathsPrint(p + 'L', maze, r, c-1, path, step+1);
        }

        // this line is where the function will be over
        // so before the function gets removed also remove the changes that were made by function i.e. make the false positions true
        maze[r][c] = true;
        path[r][c] = 0;
    }
}
