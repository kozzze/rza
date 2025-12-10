import mpi.*;

public class EvenOddExchange {
    public static void exchangeMessages() throws MPIException {
        int myRank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        int[] message = new int[1];
        message[0] = myRank;
        int tag = 0;

        if (myRank % 2 == 0) {
            if (myRank + 1 < size) {
                MPI.COMM_WORLD.Send(message, 0, 1, MPI.INT, myRank + 1, tag);
            }
        } else {
            if (myRank != 0) {
                Status status = MPI.COMM_WORLD.Recv(message, 0, 1, MPI.INT, myRank - 1, tag);
                System.out.println(myRank + " получил: " + message[0]);
            }
        }
    }
}