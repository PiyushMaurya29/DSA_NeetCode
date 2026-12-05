class Solution {
    int r, c;
    int[][] directions;

    public void solveDFS(int i, int j, int original, int color, int[][] image){
        image[i][j] = color;
        for(int[] d : directions){
            int adjRow = i + d[0];
            int adjCol = j + d[1];
            if(adjRow>=0 && adjRow<r && adjCol>=0 && adjCol<c && image[adjRow][adjCol]==original){
                solveDFS(adjRow, adjCol, original, color, image);
            }
        }
    }

    public void solveBFS(int i, int j, int original, int color, int[][] image){
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{i, j});
        image[i][j] = color;

        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            for(int[] d : directions){
                int adjRow = curr[0] + d[0];
                int adjCol = curr[1] + d[1];

                if(adjRow>=0 && adjRow<r && adjCol>=0 && adjCol<c && image[adjRow][adjCol]==original){
                    image[adjRow][adjCol] = color;
                    queue.offer(new int[]{adjRow, adjCol});
                }
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color){
            return image;
        }

        r = image.length;
        c = image[0].length;
        directions = new int[][]{{-1,0}, {0,-1}, {0,1}, {1,0}};

        // solveDFS(sr, sc, image[sr][sc], color, image);
        solveBFS(sr, sc, image[sr][sc], color, image);
        return image;
    }
}