import mpi.*;

public class RingExchangeNonBlocking {
    public static void exchangeRingNonBlocking() throws MPIException {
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
            System.out.println("Проц " + myRank + " итериция " + i + " до операций, s=" + s[0]);
            Request sendRequest = MPI.COMM_WORLD.Isend(s, 0, 1, MPI.INT, right, tag);
            Request recvRequest = MPI.COMM_WORLD.Irecv(s, 0, 1, MPI.INT, left, tag);
            sendRequest.Wait();
            recvRequest.Wait();
            s[0] += buf[0];
            System.out.println("Проц " + myRank + " итерация " + i + " после wait, s=" + s[0]);
        }

        if (myRank == 0) {
            System.out.println("Сумма: " + s[0]);
        }
    }
}