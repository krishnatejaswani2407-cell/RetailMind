package algorithms;

public class FloydWarshall {

    public void allPairsShortestPath() {

        System.out.println(
                "\nFLOYD WARSHALL MATRIX");

        int[][] dist = {

                {0,5,8,9},

                {5,0,3,4},

                {8,3,0,2},

                {9,4,2,0}
        };

        for(int i=0;i<dist.length;i++) {

            for(int j=0;j<dist.length;j++) {

                System.out.print(
                        dist[i][j] + " ");
            }

            System.out.println();
        }
    }
}