import mpi.*;
public class MPJ {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        //EvenOddExchange.exchangeMessages();
        //RingExchange.exchangeRing();
        //RingExchangeNonBlocking.exchangeRingNonBlocking();
        //Probniki.runProbnik();
        //FilterTask.runFilter();
        //MatrixVectorSchemeA.run();
        GraphTreeCheckerMPI.checkGraphIsTree(1,"/Users/kozzze/Desktop/Учеба/algorithms/src/tree2.txt");
        //GraphTreeCheckerMPI.checkGraphIsTree();
        MPI.Finalize();
        //----------------
    }
}