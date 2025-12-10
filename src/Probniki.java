import mpi.*;

public class Probniki {
    public static void runProbnik() throws MPIException {
        int TAG = 0;

        int[] data = new int[1];
        int[] buf = {1, 3, 5};
        int[] back_buf = new int[10];
        int[] back_buf2 = new int[10];

        data[0] = 777;

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (rank == 0) {
            MPI.COMM_WORLD.Send(data, 0, 1, MPI.INT, 2, TAG);
            System.out.println("0 отправил " + data[0]);
        } else if (rank == 1) {
            MPI.COMM_WORLD.Send(buf, 0, buf.length, MPI.INT, 2, TAG);
            System.out.println("1 отправил массив: 1 3 5");
        } else if (rank == 2) {
            Status st = MPI.COMM_WORLD.Probe(0, TAG);
            int count = st.Get_count(MPI.INT);
            MPI.COMM_WORLD.Recv(back_buf, 0, count, MPI.INT, 0, TAG);
            System.out.print("2 получил от 0: ");

            for (int i = 0; i < count; i++)
                System.out.print(back_buf[i] + " ");
            System.out.println();

            st = MPI.COMM_WORLD.Probe(1, TAG);
            count = st.Get_count(MPI.INT);
            MPI.COMM_WORLD.Recv(back_buf2, 0, count, MPI.INT, 1, TAG);

            System.out.print("2 получил от 1: ");
            for (int i = 0; i < count; i++)
                System.out.print(back_buf2[i] + " ");
            System.out.println();
        }

        MPI.COMM_WORLD.Barrier();
    }
}
