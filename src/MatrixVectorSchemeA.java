import mpi.*;

public class MatrixVectorSchemeA {
    static final int n1 = 5000; // число строк матрицы а
    static final int n2 = 5000; // число столбцов матрицы а и длина вектора б

    public static void run() throws Exception {
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int rowsPerProc = (n1 + size - 1) / size;
        int startRow = rank * rowsPerProc;
        int endRow = Math.min(n1, startRow + rowsPerProc);
        int localRows = endRow - startRow;

        double[][] A = new double[localRows][n2];
        double[] b = new double[n2];

        if (rank == 0) {
            double[][] fullA = new double[n1][n2];
            for (int i = 0; i < n1; i++)
                for (int j = 0; j < n2; j++)
                    fullA[i][j] = i + j;

            for (int j = 0; j < n2; j++) b[j] = 1.0;

            for (int p = 1; p < size; p++) {
                int s = p * rowsPerProc;
                int e = Math.min(n1, s + rowsPerProc);
                int r = e - s;
                double[] flat = new double[r * n2];
                int idx = 0;
                for (int i = 0; i < r; i++)
                    for (int j = 0; j < n2; j++)
                        flat[idx++] = fullA[s + i][j];
                MPI.COMM_WORLD.Send(flat, 0, r * n2, MPI.DOUBLE, p, 0);
            }

            for (int i = 0; i < localRows; i++)
                for (int j = 0; j < n2; j++)
                    A[i][j] = fullA[startRow + i][j];
        } else {
            Status status = MPI.COMM_WORLD.Probe(0, 0);
            int count = status.Get_count(MPI.DOUBLE);
            int recvRows = count / n2;
            double[] flat = new double[count];
            MPI.COMM_WORLD.Recv(flat, 0, count, MPI.DOUBLE, 0, 0);
            A = new double[recvRows][n2];
            int idx = 0;
            for (int i = 0; i < recvRows; i++)
                for (int j = 0; j < n2; j++)
                    A[i][j] = flat[idx++];
            localRows = recvRows;
            startRow = rank * rowsPerProc;
        }

        MPI.COMM_WORLD.Bcast(b, 0, n2, MPI.DOUBLE, 0);
        MPI.COMM_WORLD.Barrier();
        long t0 = System.currentTimeMillis();

        double[] cLocal = new double[localRows];
        for (int i = 0; i < localRows; i++) {
            double sum = 0.0;
            for (int j = 0; j < n2; j++) sum += A[i][j] * b[j];
            cLocal[i] = sum;
        }

        if (rank == 0) {
            double[] cGlobal = new double[n1];
            System.arraycopy(cLocal, 0, cGlobal, startRow, localRows);
            for (int p = 1; p < size; p++) {
                Status s = MPI.COMM_WORLD.Probe(p, 1);
                int count = s.Get_count(MPI.DOUBLE);
                double[] buf = new double[count];
                MPI.COMM_WORLD.Recv(buf, 0, count, MPI.DOUBLE, p, 1);
                int offset = p * rowsPerProc;
                System.arraycopy(buf, 0, cGlobal, offset, count);
            }
            MPI.COMM_WORLD.Barrier();
            long t1 = System.currentTimeMillis();
            System.out.println("Res: p=" + size +
                    " n1=" + n1 + " n2=" + n2 + " time_ms=" + (t1 - t0));
            System.out.println("C[0]=" + cGlobal[0] + (n1 > 1 ? " C[1]=" + cGlobal[1] : ""));
        } else {
            MPI.COMM_WORLD.Send(cLocal, 0, localRows, MPI.DOUBLE, 0, 1);
        }
    }
}
