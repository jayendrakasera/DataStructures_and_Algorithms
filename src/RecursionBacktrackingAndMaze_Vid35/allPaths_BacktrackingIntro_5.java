package RecursionBacktrackingAndMaze_Vid35;

public class allPaths_BacktrackingIntro_5 {
    public static void main(String[] args) {
        boolean[][] baord = {{true, true, true},
                            {true, true, true},
                            {true, true, true}
        };
        allPaths("", baord, 0, 0);
    }

    static void allPaths ( String p, boolean[][] maze, int r , int c){
        if (r == maze.length -1 && c == maze[0].length-1){
            System.out.println(p);
            return;
        }


        if (!maze[r][c] /* maze[r][c] == false */ ){
            return;
        }

        maze[r][c]= false;
        if (r < maze.length -1){
            allPaths(p + 'D' , maze , r+1, c);
        }

        if (c < maze[0].length-1){
            allPaths(p + 'R', maze, r, c +1);
        }

        if (r > 0){
            allPaths(p + 'U' , maze, r-1, c);
        }

        if (c > 0){
            allPaths(p + 'L', maze, r, c-1);
        }

        // this line is where the function will be over
        // so before the function gets removed also remove the changes that were made by function i.e. make the false positions true
        maze[r][c] = true;
    }
}
