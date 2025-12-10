import mpi.*;

public class RingExchange {
    public static void exchangeRing() throws MPIException {
        int myRank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        int[] buf = new int[1];
        int[] s = new int[1];
        buf[0] = myRank;
        s[0] = myRank;
        int tag = 0;
        int left = (myRank - 1 + size) % size;
        int right = (myRank + 1) % size;
        MPI.COMM_WORLD.Barrier();

        for (int i = 0; i < size - 1; i++) {
            System.out.println("Проц " + myRank + " итерация " + i + " до send/recv, s=" + s[0]);
            int[] recvBuf = new int[1];
            Status status = MPI.COMM_WORLD.Sendrecv(s, 0, 1, MPI.INT, right, tag,
                    recvBuf, 0, 1, MPI.INT, left, tag);
            s[0] = recvBuf[0] + buf[0]; 
            System.out.println("Проц " + myRank + " итерация " + i + " после send/recv, s=" + s[0]);
        }

        if (myRank == 0) {
            System.out.println("Сумма: " + s[0]);
        }

    }

}