import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Moksha Patam
 * A puzzle created by Zach Blick
 * for Adventures in Algorithms
 * at Menlo School in Atherton, CA
 *
 * Completed by: [Jacob Lowe]
 *
 */

public class MokshaPatam {

    /**
     * TODO: Complete this function, fewestMoves(), to return the minimum number of moves
     *  to reach the final square on a board with the given size, ladders, and snakes.
     */
    public static int fewestMoves(int boardsize, int[][] ladders, int[][] snakes) {

        // Map out the locations of the ladders and snakes
        int[] boardMap = new int[boardsize + 1];

        // Set each location to represent nothing
        for (int i = 0; i <= boardsize; i++) {
            boardMap[i] = i;
        }

        // Add ladders to the map
        for (int[] ladder : ladders) {
            boardMap[ladder[0]] = ladder[1];
        }

        // Add snakes to the map
        for (int[] snake : snakes) {
            boardMap[snake[0]] = snake[1];
        }

        // Boolean array to keep track of visited squares to prevent revisiting
        boolean[] visited = new boolean[boardsize + 1];

        // Queue to hold pairs of the location and number of moves taken
        Queue<int[]> queue = new LinkedList<>();

        // Start from square 1 and 0 moves and mark as visited
        queue.add(new int[] {1, 0});
        visited[1] = true;

        // Check all reachable positions using the BFS loop
        while (!queue.isEmpty()) {

            // Current square
            int[] currentSquare = queue.poll();

            //  Current location
            int location = currentSquare[0];

            // Current move count
            int moveCount = currentSquare[1];

            // If we've reached the last square return the move count
            if (location == boardsize) {
                System.out.println(moveCount);
                return moveCount;
            }

            // Simulate a 6 sided dice roll
            for (int i = 1; i <= 6; i++) {
                int nextLocation = location + i;

                // Check if the next location is within the board
                if (nextLocation <= boardsize) {

                    // Move to wherever the boardMap says to go
                    nextLocation = boardMap[nextLocation];

                    // If this location hasn't been visited then add it to the queue
                    if (!visited[nextLocation]) {
                        visited[nextLocation] = true;

                        // Increment the move count by 1
                        queue.add(new int[]{nextLocation, moveCount + 1});
                    }
                }
            }
        }
        return -1;
    }
}
