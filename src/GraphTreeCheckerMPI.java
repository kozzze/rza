import mpi.*;
import java.io.*;
import java.util.*;

public class GraphTreeCheckerMPI {

    public static void checkGraphIsTree() throws MPIException {
        int n = 100;
        int[][] adj = generateRandomGraph(n);
        checkGraphIsTreeInternal(adj);
    }

    public static void checkGraphIsTree(int mode, String path) throws MPIException {
        if (mode == 1) {
            int[][] adj = readMatrixFromFile(path);
            checkGraphIsTreeInternal(adj);
        }
    }

    private static void checkGraphIsTreeInternal(int[][] adj) throws MPIException {
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        long startTime = 0;
        if (rank == 0) startTime = System.currentTimeMillis();

        int n = adj.length;

        int base = n / size;
        int extra = n % size;
        int start = rank * base + Math.min(rank, extra);
        int rows = base + (rank < extra ? 1 : 0);

        int localEdges = 0;
        for (int i = start; i < start + rows; i++)
            for (int j = i + 1; j < n; j++)
                if (adj[i][j] == 1) localEdges++;


        int[] globalEdges = new int[1];
        MPI.COMM_WORLD.Reduce(new int[]{localEdges}, 0, globalEdges, 0, 1, MPI.INT, MPI.SUM, 0);


        if (rank == 0) {
            boolean[] visited = new boolean[n];
            dfs(0, adj, visited);

            boolean connected = true;
            for (boolean v : visited)
                if (!v) {
                    connected = false;
                    break;
                }

            System.out.println("Число ребер: " + globalEdges[0]);

            if (connected && globalEdges[0] == n - 1)
                System.out.println("Граф является деревом.");
            else
                System.out.println("Граф не является деревом.");

            long end = System.currentTimeMillis();
            System.out.println("Время выполнения: " + (end - startTime) + " мс");
        }
    }

    private static void dfs(int v, int[][] adj, boolean[] visited) {
        visited[v] = true;
        for (int u = 0; u < adj.length; u++)
            if (adj[v][u] == 1 && !visited[u])
                dfs(u, adj, visited);
    }

    private static int[][] generateRandomGraph(int n) {
        Random r = new Random();
        int[][] adj = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (r.nextDouble() < 0.2) {
                    adj[i][j] = 1;
                    adj[j][i] = 1;
                }
        return adj;
    }

    private static int[][] readMatrixFromFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            List<int[]> rows = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("\\s+");
                int[] row = new int[parts.length];
                for (int i = 0; i < parts.length; i++)
                    row[i] = Integer.parseInt(parts[i]);
                rows.add(row);
            }
            return rows.toArray(new int[0][]);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла: " + path, e);
        }
    }
}
